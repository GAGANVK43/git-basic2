package com.nourishlink.notification.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public class SendNotificationRequestDto {

    @NotNull(message = "Recipient user ID is required")
    private UUID userId;

    @NotBlank(message = "Notification title is required")
    private String title;

    @NotBlank(message = "Notification message is required")
    private String message;

    private String channel = "IN_APP";
    private String type = "GENERAL";

    public SendNotificationRequestDto() {}

    public SendNotificationRequestDto(UUID userId, String title, String message, String channel, String type) {
        this.userId = userId;
        this.title = title;
        this.message = message;
        this.channel = channel;
        this.type = type;
    }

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
}
