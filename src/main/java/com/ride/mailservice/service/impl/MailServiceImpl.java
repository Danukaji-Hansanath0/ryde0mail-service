package com.ride.mailservice.service.impl;

import com.ride.mailservice.dto.EmailRequest;
import com.ride.mailservice.dto.EmailResult;
import com.ride.mailservice.dto.MailBoxData;
import com.ride.mailservice.model.*;
import com.ride.mailservice.provider.EmailMessage;
import com.ride.mailservice.provider.EmailProvider;
import com.ride.mailservice.provider.ProviderSelector;
import com.ride.mailservice.repository.*;
import com.ride.mailservice.service.MailService;
import com.ride.mailservice.template.TemplateRenderer;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
/**
 * Implementation of the MailService interface.
 * Provides functionality to send emails using a selected email provider.
 * Includes resilience mechanisms such as retries and circuit breakers.
 */
@AllArgsConstructor
@Service
@Slf4j
public class MailServiceImpl implements MailService {

    private final TemplateRenderer renderer; // Renders email templates with provided data
    private final ProviderSelector providerSelector; // Selects an appropriate email provider
    private final MailboxRepository mailboxRepository; // Repository for mailbox data
    private final MessageRepository messageRepository; // Repository for message data
    private final MessageBodyRepository messageBodyRepository; // Repository for message body data
    private final MailboxMessageRepository mailboxMessageRepository; // Repository for mailbox-message relationships
    private final MailRepository mailRepository; // Repository for mail data
    private final MailSubjectRepository mailSubjectRepository; // Repository for mail subjects
    /**
     * Sends an email based on the provided EmailRequest.
     * Applies retry and circuit breaker mechanisms to handle failures.
     *
     * @param request The email request containing details such as recipients, subject, and template data.
     * @return EmailResult containing the status and details of the email sending operation.
     * @throws RuntimeException if the selected provider fails to send the email.
     */
   @Override
@Retry(name = "mail-sender", fallbackMethod = "onRetryExhausted")
@CircuitBreaker(name = "mail-sender", fallbackMethod = "onCircuitOpen")
public EmailResult sendEmail(EmailRequest request) {
    String userId = request.getUserId();
    log.info("Starting to send email with messageId={}", request.getMessageId());

    String body = renderer.render(request.getTemplate(), request.getModel());
    log.debug("Rendered email body for messageId={}", request.getMessageId());

    EmailMessage msg = new EmailMessage(
            request.getFrom(),
            request.getTo(),
            request.getCc(),
            request.getBcc(),
            request.getSubject(),
            body,
            request.isHtml()
    );

    log.debug("Created EmailMessage object for messageId={}", request.getMessageId());

    log.info("start the insert data for mailbox");
    Mailbox data = createMailBox(
            new MailBoxData(
                    java.util.UUID.fromString(userId),
                    com.ride.mailservice.model.MailboxType.INBOX,
                    10485760L
            )
    );
    Message message = messageRepository.save(
            Message.builder()
                    .id(java.util.UUID.fromString(request.getMessageId()))
                    .fromAddress(request.getFrom())
                    .subject(request.getSubject())
                    .build()
    );

    MessageBody messageBody = messageBodyRepository.save(
            MessageBody.builder()
                    .message(message)
                    .textBody(request.isHtml() ? null : body)
                    .htmlBody(request.isHtml() ? body : null)
                    .build()
    );
    log.info("Inserted data into mailbox for messageId={}", request.getMessageId());

    MailboxMessage mailboxMessage = mailboxMessageRepository.save(
            MailboxMessage.builder()
                    .mailbox(data)
                    .message(message)
                    .sent(false)
                    .build()
    );
    log.info("Linked message to mailbox for messageId={}", request.getMessageId());

    EmailProvider provider = providerSelector.select();
    log.info("Selected email provider '{}' for messageId={}", provider.getName(), request.getMessageId());

    EmailResult result = provider.send(msg);
    log.info("Email sent with status '{}' for messageId={}", result.getStatus(), request.getMessageId());

    if (result.getStatus() == EmailResult.Status.FAILED) {
        log.error("Email sending failed for messageId={} using provider '{}': {}", request.getMessageId(), provider.getName(), result.getError());
        throw new RuntimeException("Provider " + provider.getName() + " failed: " + result.getError());
    }

    // Update sent status to true on successful send
    mailboxMessage.setSent(true);
    mailboxMessage.setSentAt(java.time.LocalDateTime.now());
    mailboxMessageRepository.save(mailboxMessage);
    log.info("Marked message as sent for messageId={}", request.getMessageId());

    // Save mail data to mails table for each recipient
    saveMails(request, body, java.util.UUID.fromString(userId));
    log.info("Saved mail records for messageId={}", request.getMessageId());

    log.info("Email successfully sent for messageId={}", request.getMessageId());
    return EmailResult.builder()
            .messageId(request.getMessageId())
            .provider(provider.getName())
            .status(result.getStatus())
            .build();
}

    /**
     * Fallback method invoked when retries are exhausted.
     *
     * @param req The original email request.
     * @param ex  The exception that caused the retries to fail.
     * @return EmailResult indicating the failure status.
     */
    private EmailResult onRetryExhausted(@NonNull EmailRequest req, @NonNull Throwable ex) {
        log.error("Email send retries exhausted for messageId={}, err={}", req.getMessageId(), ex.toString());
        return EmailResult.builder()
                .messageId(req.getMessageId())
                .provider("unknown")
                .status(EmailResult.Status.FAILED)
                .error(ex.getMessage())
                .build();
    }

    /**
     * Fallback method invoked when the circuit breaker is open.
     *
     * @param req The original email request.
     * @param ex  The exception that caused the circuit breaker to open.
     * @return EmailResult indicating the retrying status due to circuit breaker.
     */
    private EmailResult onCircuitOpen(@NonNull EmailRequest req, @NonNull Throwable ex) {
        log.error("Circuit open for email messageId={}, err={}", req.getMessageId(), ex.toString());
        return EmailResult.builder()
                .messageId(req.getMessageId())
                .provider("circuit-breaker")
                .status(EmailResult.Status.RETRYING)
                .error("Circuit open: " + ex.getMessage())
                .build();
    }

    public Mailbox createMailBox(@NonNull MailBoxData data) {
        Mailbox mailbox;
        if (mailboxRepository.existsByUserIdAndType(data.userId(), data.type())) {
            log.info(
                    "Mailbox of type '{}' already exists for userId={}",
                    data.type(),
                    data.userId()
            );
            mailbox = mailboxRepository.findByUserId(data.userId()).stream()
                    .filter(mb -> mb.getType() == data.type())
                    .findFirst()
                    .orElseThrow();
            return mailbox;
        }
        mailbox = mailboxRepository.save(
                com.ride.mailservice.model.Mailbox.builder()
                        .userId(data.userId())
                        .type(data.type())
                        .quotaBytes(data.quotaBytes())
                        .build()
        );
        log.info(
                "Created mailbox of type '{}' for userId={}",
                data.type(),
                data.userId()
        );
        return mailbox;
    }

    /**
     * Saves mail records to the mails table for each recipient.
     *
     * @param request The email request containing recipients and subject
     * @param body The rendered email body
     * @param userId The user ID who sent the email
     */
    private void saveMails(@NonNull EmailRequest request, @NonNull String body, java.util.UUID userId) {
        // Get or create mail subject
        MailSubject mailSubject = mailSubjectRepository.findBySubject(request.getSubject())
                .orElseGet(() -> {
                    MailSubject newSubject = MailSubject.builder()
                            .subject(request.getSubject())
                            .build();
                    return mailSubjectRepository.save(newSubject);
                });

        // Save mail records for all recipients (to, cc, bcc)
        java.util.List<String> allRecipients = new java.util.ArrayList<>();
        if (request.getTo() != null) {
            allRecipients.addAll(request.getTo());
        }
        if (request.getCc() != null) {
            allRecipients.addAll(request.getCc());
        }
        if (request.getBcc() != null) {
            allRecipients.addAll(request.getBcc());
        }

        for (String recipient : allRecipients) {
            Mail mail = Mail.builder()
                    .userId(userId)
                    .recipient(recipient)
                    .subject(mailSubject)
                    .body(body)
                    .build();
            mailRepository.save(mail);
            log.debug("Saved mail record for recipient={}", recipient);
        }
    }
}