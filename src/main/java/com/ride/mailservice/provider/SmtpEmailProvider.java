package com.ride.mailservice.provider;

    import com.ride.mailservice.dto.EmailResult;
    import jakarta.mail.MessagingException;
    import jakarta.mail.internet.MimeMessage;
    import lombok.AllArgsConstructor;
    import org.jspecify.annotations.NonNull;
    import org.springframework.mail.MailException;
    import org.springframework.mail.SimpleMailMessage;
    import org.springframework.mail.javamail.JavaMailSender;
    import org.springframework.mail.javamail.MimeMessageHelper;
    import org.springframework.stereotype.Component;

    /**
     * Implementation of the EmailProvider interface using SMTP.
     * This class handles sending emails via an SMTP server, supporting both plain text and HTML formats.
     */
    @Component
    @AllArgsConstructor
    public class SmtpEmailProvider implements EmailProvider {

        private final JavaMailSender mailSender;

        /**
         * Returns the name of the email provider.
         *
         * @return the name of the provider ("smtp").
         */
        @Override
        public String getName() {
            return "smtp";
        }

        /**
         * Checks the health of the email provider.
         * Currently, this implementation always returns true.
         *
         * @return true if the provider is healthy.
         */
        @Override
        public boolean isHealthy() {
            return true;
        }

        /**
         * Sends an email message using the SMTP provider.
         *
         * @param message the email message to be sent.
         * @return the result of the email sending operation.
         */
        @Override
        public EmailResult send(@NonNull EmailMessage message) {
            try {
                if (message.isHtml()) {
                    sendHtmlEmail(message);
                } else {
                    sendPlainTextEmail(message);
                }
                return buildEmailResult(EmailResult.Status.SENT, null);
            } catch (MailException | MessagingException e) {
                return buildEmailResult(EmailResult.Status.FAILED, e.getMessage());
            }
        }

        /**
         * Sends an HTML email.
         *
         * @param message the email message to be sent.
         * @throws MessagingException if an error occurs while creating or sending the email.
         */
        private void sendHtmlEmail(EmailMessage message) throws MessagingException {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "UTF-8");

            setCommonEmailFields(new MimeMailSetter(helper), message);

            helper.setText(message.getBody(), true);
            mailSender.send(mimeMessage);
        }

        /**
         * Sends a plain text email.
         *
         * @param message the email message to be sent.
         * @throws MessagingException if an error occurs while creating or sending the email.
         */
        private void sendPlainTextEmail(EmailMessage message) throws MessagingException {
            SimpleMailMessage simple = new SimpleMailMessage();

            setCommonEmailFields(new SimpleMailSetter(simple), message);

            simple.setText(message.getBody());
            mailSender.send(simple);
        }

        /**
         * Sets common fields (e.g., from, to, cc, bcc, subject) for an email message.
         *
         * @param mail    the mail setter to configure the email fields.
         * @param message the email message containing the field values.
         * @throws MessagingException if an error occurs while setting the fields.
         */
        private void setCommonEmailFields(@NonNull MailSetter mail, @NonNull EmailMessage message)
                throws MessagingException {

            mail.setFrom(message.getFrom());
            mail.setTo(message.getTo().toArray(new String[0]));

            if (message.getCc() != null)
                mail.setCc(message.getCc().toArray(new String[0]));

            if (message.getBcc() != null)
                mail.setBcc(message.getBcc().toArray(new String[0]));

            mail.setSubject(message.getSubject());
        }

        /**
         * Builds an EmailResult object.
         *
         * @param status the status of the email sending operation.
         * @param error  the error message, if any.
         * @return the constructed EmailResult object.
         */
        private EmailResult buildEmailResult(EmailResult.Status status, String error) {
            return EmailResult.builder()
                    .provider(getName())
                    .status(status)
                    .error(error)
                    .build();
        }
    }