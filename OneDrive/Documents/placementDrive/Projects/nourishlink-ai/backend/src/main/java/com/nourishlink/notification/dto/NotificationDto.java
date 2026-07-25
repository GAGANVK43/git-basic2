package com.nourishlink.notification.dto;

import java.time.ZonedDateTime;
import java.util.UUID;

public class NotificationDto {

    private UUID id;
    private UUID userId;
    private String title;
    private String message;
    private String channel;
    private String type;
    private Boolean isRead;
    private ZonedDateTime readAt;
    private ZonedDateTime createdAt;

    public NotificationDto() {}

    public NotificationDto(UUID id, UUID userId, String title, String message, String channel, String type, Boolean isRead, ZonedDateTime readAt, ZonedDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.message = message;
        this.channel = channel;
        this.type = type;
        this.isRead = isRead;
        this.readAt = readAt;
        this.createdAt = createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private UUID userId;
        private String title;
        private String message;
        private String channel;
        private String type;
        private Boolean isRead;
        private ZonedDateTime readAt;
        private ZonedDateTime createdAt;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder userId(UUID userId) { this.userId = userId; return this; }
        public Builder title(String title) { this.title = title; return this; }
        public Builder message(String message) { this.message = message; return this; }
        public Builder channel(String channel) { this.channel = channel; return this; }
        public Builder type(String type) { this.type = type; return this; }
        public Builder isRead(Boolean isRead) { this.isRead = isRead; return this; }
        public Builder readAt(ZonedDateTime readAt) { this.readAt = readAt; return this; }
        public Builder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }

        public NotificationDto build() {
            return new NotificationDto(id, userId, title, message, channel, type, isRead, readAt, createdAt);
        }
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getChannel() { return channel; }
    public void setChannel(String channel) { this.channel = channel; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Boolean getIsRead() { return isRead; }
    public void setIsRead(Boolean isRead) { this.isRead = isRead; }
    public ZonedDateTime getReadAt() { return readAt; }
    public void setReadAt(ZonedDateTime readAt) { this.readAt = readAt; }
    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }
}
