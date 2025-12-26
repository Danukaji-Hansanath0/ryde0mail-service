package com.ride.mailservice.dto;

import java.time.LocalDateTime;

public record MailResponse(
   String userId,
   String emailAddress,
   String subject,
   boolean isSent,
   LocalDateTime createdAt,
   LocalDateTime sentAt,
   String body
) {}
