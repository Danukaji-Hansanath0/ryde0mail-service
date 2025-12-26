package com.ride.mailservice.repository;

import com.ride.mailservice.model.MessageBody;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface MessageBodyRepository extends JpaRepository<MessageBody, UUID> {
}

