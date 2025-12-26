package com.ride.mailservice.service;

import com.ride.mailservice.dto.MailDataResponse;
import com.ride.mailservice.dto.PageResponse;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface MailDataService {

    PageResponse<MailDataResponse> getAllMails(Pageable pageable);

    PageResponse<MailDataResponse> searchMailsByEmail(String email, Pageable pageable);

    PageResponse<MailDataResponse> getMailsByUserEmail(String email, Pageable pageable);

    PageResponse<MailDataResponse> getMailsByUserId(UUID userId, Pageable pageable);

    PageResponse<MailDataResponse> getMailsBySubject(String subject, Pageable pageable);

    MailDataResponse getMailById(UUID id);

}
