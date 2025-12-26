package com.ride.mailservice.dto;
public class EmailResult {

    public enum Status {
        SENT,
        FAILED,
        RETRYING
    }

    private final String messageId;
    private final String provider;
    private final Status status;
    private final String error;

    private EmailResult(Builder b) {
        this.messageId = b.messageId;
        this.provider = b.provider;
        this.status = b.status;
        this.error = b.error;
    }

    public String getMessageId() { return messageId; }
    public String getProvider() { return provider; }
    public Status getStatus() { return status; }
    public String getError() { return error; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String messageId;
        private String provider;
        private Status status;
        private String error;

        public Builder messageId(String messageId) { this.messageId = messageId; return this; }
        public Builder provider(String provider) { this.provider = provider; return this; }
        public Builder status(Status status) { this.status = status; return this; }
        public Builder error(String error) { this.error = error; return this; }
        public EmailResult build() { return new EmailResult(this); }
    }
}
