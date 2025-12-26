package com.ride.mailservice.service.impl;

import com.ride.mailservice.dto.MailDataResponse;
import com.ride.mailservice.dto.PageResponse;
import com.ride.mailservice.exception.NotFoundException;
import com.ride.mailservice.model.Mail;
import com.ride.mailservice.service.MailDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MailDataServiceImpl implements MailDataService {

    private final com.ride.mailservice.repository.MailRepository mailRepository;

    @Override
    public PageResponse<MailDataResponse> getAllMails(Pageable pageable) {
        Page<Mail> mailPage = mailRepository.findAll(pageable);
        return mapToPageResponse(mailPage);
    }

    @Override
    public PageResponse<MailDataResponse> searchMailsByEmail(String email, Pageable pageable) {
        Page<Mail> mailPage = mailRepository.findByRecipientContainingIgnoreCase(email, pageable);
        return mapToPageResponse(mailPage);
    }

    @Override
    public PageResponse<MailDataResponse> getMailsByUserEmail(String email, Pageable pageable) {
        Page<Mail> mailPage = mailRepository.findByRecipient(email, pageable);
        return mapToPageResponse(mailPage);
    }

    @Override
    public PageResponse<MailDataResponse> getMailsByUserId(UUID userId, Pageable pageable) {
        Page<Mail> mailPage = mailRepository.findByUserId(userId, pageable);
        return mapToPageResponse(mailPage);
    }

    @Override
    public PageResponse<MailDataResponse> getMailsBySubject(String subject, Pageable pageable) {
        Page<Mail> mailPage = mailRepository.findBySubject_Subject(subject, pageable);
        return mapToPageResponse(mailPage);
    }

    @Override
    public MailDataResponse getMailById(UUID id) {
        Mail mail = mailRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Mail not found with id: " + id));
        return mapToMailDataResponse(mail);
    }

    private PageResponse<MailDataResponse> mapToPageResponse(Page<Mail> mailPage) {
        return new PageResponse<>(
                mailPage.getContent().stream()
                        .map(this::mapToMailDataResponse)
                        .toList(),
                mailPage.getNumber(),
                mailPage.getSize(),
                mailPage.getTotalElements(),
                mailPage.getTotalPages(),
                mailPage.isFirst(),
                mailPage.isLast()
        );
    }

    private MailDataResponse mapToMailDataResponse(Mail mail) {
        return new MailDataResponse(
                mail.getId(),
                mail.getUserId(),
                mail.getRecipient(),
                mail.getSubject() != null ? mail.getSubject().getSubject() : null,
                mail.getBody()
        );
    }
}

