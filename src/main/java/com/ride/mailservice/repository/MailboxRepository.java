package com.ride.mailservice.repository;

import com.ride.mailservice.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface MailboxRepository extends JpaRepository<Mailbox, UUID> {
    List<Mailbox> findByUserId(UUID userId);
    boolean existsByUserIdAndType(UUID userId, MailboxType type);
}
