package com.ride.mailservice.provider;

import com.ride.mailservice.dto.EmailRequest;
import com.ride.mailservice.dto.EmailResult;

public interface EmailProvider {
    String getName();
    boolean isHealthy();
    EmailResult send(EmailMessage message);
}
