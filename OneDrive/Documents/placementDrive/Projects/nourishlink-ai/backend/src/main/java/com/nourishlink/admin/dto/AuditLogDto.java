package com.nourishlink.admin.dto;

import java.time.ZonedDateTime;
import java.util.UUID;

public class AuditLogDto {

    private UUID id;
    private UUID actorId;
    private String actorEmail;
    private String action;
    private String entityName;
    private UUID entityId;
    private String details;
    private String ipAddress;
    private ZonedDateTime timestamp;

    public AuditLogDto() {}

    public AuditLogDto(UUID id, UUID actorId, String actorEmail, String action, String entityName, UUID entityId, String details, String ipAddress, ZonedDateTime timestamp) {
        this.id = id;
        this.actorId = actorId;
        this.actorEmail = actorEmail;
        this.action = action;
        this.entityName = entityName;
        this.entityId = entityId;
        this.details = details;
        this.ipAddress = ipAddress;
        this.timestamp = timestamp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private UUID actorId;
        private String actorEmail;
        private String action;
        private String entityName;
        private UUID entityId;
        private String details;
        private String ipAddress;
        private ZonedDateTime timestamp;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder actorId(UUID actorId) { this.actorId = actorId; return this; }
        public Builder actorEmail(String actorEmail) { this.actorEmail = actorEmail; return this; }
        public Builder action(String action) { this.action = action; return this; }
        public Builder entityName(String entityName) { this.entityName = entityName; return this; }
        public Builder entityId(UUID entityId) { this.entityId = entityId; return this; }
        public Builder details(String details) { this.details = details; return this; }
        public Builder ipAddress(String ipAddress) { this.ipAddress = ipAddress; return this; }
        public Builder timestamp(ZonedDateTime timestamp) { this.timestamp = timestamp; return this; }

        public AuditLogDto build() {
            return new AuditLogDto(id, actorId, actorEmail, action, entityName, entityId, details, ipAddress, timestamp);
        }
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getActorId() { return actorId; }
    public void setActorId(UUID actorId) { this.actorId = actorId; }
    public String getActorEmail() { return actorEmail; }
    public void setActorEmail(String actorEmail) { this.actorEmail = actorEmail; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public String getEntityName() { return entityName; }
    public void setEntityName(String entityName) { this.entityName = entityName; }
    public UUID getEntityId() { return entityId; }
    public void setEntityId(UUID entityId) { this.entityId = entityId; }
    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
    public ZonedDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(ZonedDateTime timestamp) { this.timestamp = timestamp; }
}
