package com.ride.mailservice.provider;

import jakarta.mail.MessagingException;

interface MailSetter {
    void setFrom(String from) throws MessagingException;
    void setTo(String[] to) throws MessagingException;
    void setCc(String[] cc) throws MessagingException;
    void setBcc(String[] bcc) throws MessagingException;
    void setSubject(String subject) throws MessagingException;
}
