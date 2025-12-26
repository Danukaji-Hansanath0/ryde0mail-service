package com.ride.mailservice.provider;

import jakarta.mail.MessagingException;
import lombok.AllArgsConstructor;
import org.springframework.mail.javamail.MimeMessageHelper;

@AllArgsConstructor
public class MimeMailSetter implements MailSetter{
    private final MimeMessageHelper helper;

    @Override
    public void setFrom(String from) throws MessagingException {
        helper.setFrom(from);
    }

    @Override
    public void setTo(String[] to) throws MessagingException {
        helper.setTo(to);
    }

    @Override
    public void setCc(String[] cc) throws MessagingException {
        helper.setCc(cc);
    }

    @Override
    public void setBcc(String[] bcc) throws MessagingException {
        helper.setBcc(bcc);
    }

    @Override
    public void setSubject(String subject) throws MessagingException {
        helper.setSubject(subject);
    }
}
