package com.ride.mailservice.repository;
import com.ride.mailservice.model.Mail;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;
@Repository
public interface MailRepository extends JpaRepository<Mail, UUID> {
    Page<Mail> findByRecipientContainingIgnoreCase(String email, Pageable pageable);

    Page<Mail> findByRecipient(String email, Pageable pageable);

    Page<Mail> findByUserId(UUID userId, Pageable pageable);

    Page<Mail> findBySubject_Subject(String subject, Pageable pageable);
}
