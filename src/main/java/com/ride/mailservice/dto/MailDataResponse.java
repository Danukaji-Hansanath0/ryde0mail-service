package com.ride.mailservice.dto;

import java.util.UUID;

public record MailDataResponse(
    UUID id,
    UUID userId,
    String recipient,
    String subjectTitle,
    String body
) {}

