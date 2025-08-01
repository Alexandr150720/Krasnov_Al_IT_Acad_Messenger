package by.it_academy.jd2.mk_jd2_111_25_7.core.model;

import java.time.LocalDateTime;

public class Message {

    private long id;
    private LocalDateTime sentAt;
    private String sender;
    private String recipient;
    private String text;

    public Message(Builder builder) {
        this.id = builder.id;
        this.sentAt = builder.sentAt;
        this.sender = builder.sender;
        this.recipient = builder.recipient;
        this.text = builder.text;
    }

    public long getId() {
        return id;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public String getSender() {
        return sender;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getText() {
        return text;
    }

    public static class Builder {

        private long id;
        private LocalDateTime sentAt;
        private String sender;
        private String recipient;
        private String text;

        public Builder setText(String text) {
            this.text = text;
            return this;
        }

        public Builder setRecipient(String recipient) {
            this.recipient = recipient;
            return this;
        }

        public Builder setSender(String sender) {
            this.sender = sender;
            return this;
        }

        public Builder setSentAt(LocalDateTime sentAt) {
            this.sentAt = sentAt;
            return this;
        }

        public Builder setId(long id) {
            this.id = id;
            return this;
        }

        public Message build(){
            return new Message(this);
        }
    }

}
