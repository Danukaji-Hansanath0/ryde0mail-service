package com.ride.mailservice.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Getter;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@Getter
@JsonDeserialize(builder = EmailRequest.Builder.class)
public class EmailRequest {
    private final String userId;
    private final String messageId;
    private final String from;
    private final List<String> to;
    private final List<String> cc;
    private final List<String> bcc;
    private final String subject;
    private final String template; // template name, e.g., "welcome"
    private final Map<String, Object> model; // variables for the template
    private final boolean html;

    private EmailRequest(Builder b) {
        this.userId = Objects.requireNonNull(b.userId, "userId is required");
        this.messageId = b.messageId != null ? b.messageId : UUID.randomUUID().toString();
        this.from = Objects.requireNonNull(b.from, "from is required");
        this.to = Objects.requireNonNull(b.to, "to is required");
        this.cc = b.cc;
        this.bcc = b.bcc;
        this.subject = Objects.requireNonNull(b.subject, "subject is required");
        this.template = Objects.requireNonNull(b.template, "template is required");
        this.model = b.model;
        this.html = b.html;
    }

    public static Builder builder() {
        return new Builder();
    }

    @JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        private String userId;
        private String messageId;
        private String from;
        private List<String> to;
        private List<String> cc;
        private List<String> bcc;
        private String subject;
        private String template;
        private Map<String, Object> model;
        private boolean html = true;

        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        public Builder messageId(String messageId) {
            this.messageId = messageId;
            return this;
        }

        public Builder from(String from) {
            this.from = from;
            return this;
        }

        public Builder to(List<String> to) {
            this.to = to;
            return this;
        }

        public Builder cc(List<String> cc) {
            this.cc = cc;
            return this;
        }

        public Builder bcc(List<String> bcc) {
            this.bcc = bcc;
            return this;
        }

        public Builder subject(String subject) {
            this.subject = subject;
            return this;
        }

        public Builder template(String template) {
            this.template = template;
            return this;
        }

        public Builder model(Map<String, Object> model) {
            this.model = model;
            return this;
        }

        public Builder html(boolean html) {
            this.html = html;
            return this;
        }

        public EmailRequest build() {
            return new EmailRequest(this);
        }
    }
}