package com.ride.mailservice.repository;
import com.ride.mailservice.model.MailSubject;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;
public interface MailSubjectRepository extends JpaRepository<MailSubject, UUID> {
    boolean existsBySubject(String subject);
    Optional<MailSubject> findBySubject(String subject);
}
