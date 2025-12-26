package com.ride.mailservice.repository;

import com.ride.mailservice.model.MailTypes;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MailTypesRepository extends JpaRepository<MailTypes, UUID> {
    long count();
}