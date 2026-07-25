package com.nourishlink.notification.entity;

import com.nourishlink.user.entity.User;
import jakarta.persistence.*;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, length = 1000)
    private String message;

    @Column(nullable = false, length = 50)
    private String channel = "IN_APP"; // IN_APP, SMS, WHATSAPP, EMAIL

    @Column(nullable = false, length = 50)
    private String type = "GENERAL"; // ORDER_CLAIMED, DELIVERY_DISPATCHED, FOOD_EXPIRING_SOON, PAYMENT_RECEIVED

    @Column(name = "is_read", nullable = false)
    private Boolean isRead = false;

    @Column(name = "read_at")
    private ZonedDateTime readAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @Version
    private Long version;

    public Notification() {}

    public Notification(UUID id, User user, String title, String message, String channel, String type, Boolean isRead, ZonedDateTime readAt, ZonedDateTime createdAt, Long version) {
        this.id = id;
        this.user = user;
        this.title = title;
        this.message = message;
        this.channel = channel != null ? channel : "IN_APP";
        this.type = type != null ? type : "GENERAL";
        this.isRead = isRead != null ? isRead : false;
        this.readAt = readAt;
        this.createdAt = createdAt;
        this.version = version;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = ZonedDateTime.now();
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private User user;
        private String title;
        private String message;
        private String channel = "IN_APP";
        private String type = "GENERAL";
        private Boolean isRead = false;
        private ZonedDateTime readAt;
        private ZonedDateTime createdAt;
        private Long version;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder user(User user) { this.user = user; return this; }
        public Builder title(String title) { this.title = title; return this; }
        public Builder message(String message) { this.message = message; return this; }
        public Builder channel(String channel) { this.channel = channel; return this; }
        public Builder type(String type) { this.type = type; return this; }
        public Builder isRead(Boolean isRead) { this.isRead = isRead; return this; }
        public Builder readAt(ZonedDateTime readAt) { this.readAt = readAt; return this; }
        public Builder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder version(Long version) { this.version = version; return this; }

        public Notification build() {
            return new Notification(id, user, title, message, channel, type, isRead, readAt, createdAt, version);
        }
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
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
    public Long getVersion() { return version; }
}
