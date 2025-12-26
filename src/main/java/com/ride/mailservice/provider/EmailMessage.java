package com.ride.mailservice.provider;

import java.util.List;

public class EmailMessage {
    private final String from;
    private final List<String> to;
    private final List<String> cc;
    private final List<String> bcc;
    private final String subject;
    private final String body;
    private final boolean html;

    public EmailMessage(String from, List<String> to, List<String> cc, List<String> bcc,
                        String subject, String body, boolean html) {
        this.from = from;
        this.to = to;
        this.cc = cc;
        this.bcc = bcc;
        this.subject = subject;
        this.body = body;
        this.html = html;
    }

    public String getFrom() { return from; }
    public List<String> getTo() { return to; }
    public List<String> getCc() { return cc; }
    public List<String> getBcc() { return bcc; }
    public String getSubject() { return subject; }
    public String getBody() { return body; }
    public boolean isHtml() { return html; }
}
