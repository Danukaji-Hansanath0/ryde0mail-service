package com.ride.mailservice.provider;

import jakarta.mail.MessagingException;
import lombok.AllArgsConstructor;
import org.springframework.mail.SimpleMailMessage;

@AllArgsConstructor
public class SimpleMailSetter implements MailSetter{
    private final SimpleMailMessage simple;

    public void setFrom(String from) {
        simple.setFrom(from);
    }

    public void setTo(String[] to) {
        simple.setTo(to);
    }

    public void setCc(String[] cc) {
        simple.setCc(cc);
    }

    public void setBcc(String[] bcc) {
        simple.setBcc(bcc);
    }

    public void setSubject(String subject) {
        simple.setSubject(subject);
    }
}
