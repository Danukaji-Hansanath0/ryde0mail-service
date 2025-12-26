package com.ride.mailservice.dto;

import com.ride.mailservice.model.MailboxType;

import java.util.UUID;

public record MailBoxData(
        UUID userId,
        MailboxType type,
        long quotaBytes
) {
}
