package com.ride.mailservice.service;

import com.ride.mailservice.dto.EmailRequest;
import com.ride.mailservice.dto.EmailResult;

public interface MailService {
    EmailResult sendEmail(EmailRequest request);
}
