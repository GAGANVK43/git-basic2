package com.nourishlink.user.dto;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

public class UserResponse {

    private UUID id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String profilePhotoUrl;
    private boolean isEmailVerified;
    private boolean isPhoneVerified;
    private boolean isActive;
    private String verificationStatus;
    private List<String> roles;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;

    public UserResponse() {}

    public UserResponse(UUID id, String fullName, String email, String phoneNumber, String profilePhotoUrl,
                        boolean isEmailVerified, boolean isPhoneVerified, boolean isActive, String verificationStatus,
                        List<String> roles, ZonedDateTime createdAt, ZonedDateTime updatedAt) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.profilePhotoUrl = profilePhotoUrl;
        this.isEmailVerified = isEmailVerified;
        this.isPhoneVerified = isPhoneVerified;
        this.isActive = isActive;
        this.verificationStatus = verificationStatus;
        this.roles = roles;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getProfilePhotoUrl() { return profilePhotoUrl; }
    public void setProfilePhotoUrl(String profilePhotoUrl) { this.profilePhotoUrl = profilePhotoUrl; }

    public boolean isEmailVerified() { return isEmailVerified; }
    public void setEmailVerified(boolean emailVerified) { isEmailVerified = emailVerified; }

    public boolean isPhoneVerified() { return isPhoneVerified; }
    public void setPhoneVerified(boolean phoneVerified) { isPhoneVerified = phoneVerified; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public String getVerificationStatus() { return verificationStatus; }
    public void setVerificationStatus(String verificationStatus) { this.verificationStatus = verificationStatus; }

    public List<String> getRoles() { return roles; }
    public void setRoles(List<String> roles) { this.roles = roles; }

    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }

    public ZonedDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(ZonedDateTime updatedAt) { this.updatedAt = updatedAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID id;
        private String fullName;
        private String email;
        private String phoneNumber;
        private String profilePhotoUrl;
        private boolean isEmailVerified;
        private boolean isPhoneVerified;
        private boolean isActive;
        private String verificationStatus;
        private List<String> roles;
        private ZonedDateTime createdAt;
        private ZonedDateTime updatedAt;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder fullName(String fullName) { this.fullName = fullName; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder phoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; return this; }
        public Builder profilePhotoUrl(String profilePhotoUrl) { this.profilePhotoUrl = profilePhotoUrl; return this; }
        public Builder isEmailVerified(boolean isEmailVerified) { this.isEmailVerified = isEmailVerified; return this; }
        public Builder isPhoneVerified(boolean isPhoneVerified) { this.isPhoneVerified = isPhoneVerified; return this; }
        public Builder isActive(boolean isActive) { this.isActive = isActive; return this; }
        public Builder verificationStatus(String verificationStatus) { this.verificationStatus = verificationStatus; return this; }
        public Builder roles(List<String> roles) { this.roles = roles; return this; }
        public Builder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(ZonedDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public UserResponse build() {
            return new UserResponse(id, fullName, email, phoneNumber, profilePhotoUrl, isEmailVerified, isPhoneVerified, isActive, verificationStatus, roles, createdAt, updatedAt);
        }
    }
}
