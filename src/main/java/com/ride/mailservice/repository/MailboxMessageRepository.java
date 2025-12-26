package com.ride.mailservice.repository;

import com.ride.mailservice.model.*;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface MailboxMessageRepository extends JpaRepository<MailboxMessage, UUID> {
    Page<MailboxMessage> findByMailbox_Id(UUID mailboxId, Pageable pageable);
}

