package com.ride.mailservice.controller;

import com.ride.mailservice.dto.EmailRequest;
import com.ride.mailservice.dto.EmailResult;
import com.ride.mailservice.service.MailService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/mail")
@AllArgsConstructor
public class MailController {
    private final MailService mailService;
    @PostMapping("/send-mail")
    public ResponseEntity<EmailResult> sendMail(@RequestBody EmailRequest request) {
        return  ResponseEntity.ok(mailService.sendEmail(request));
    }
}
