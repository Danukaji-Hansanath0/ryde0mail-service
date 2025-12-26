package com.ride.mailservice.repository;

import com.ride.mailservice.model.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface AttachmentRepository extends JpaRepository<Attachment, UUID> {
    List<Attachment> findByMessage_Id(UUID messageId);
}

