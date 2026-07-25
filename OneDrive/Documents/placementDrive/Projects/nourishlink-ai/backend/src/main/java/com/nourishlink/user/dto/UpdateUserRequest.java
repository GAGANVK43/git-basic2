package com.nourishlink.user.dto;

import jakarta.validation.constraints.NotBlank;

public class UpdateUserRequest {

    @NotBlank(message = "Full name cannot be blank")
    private String fullName;

    private String phoneNumber;

    private String profilePhotoUrl;

    public UpdateUserRequest() {}

    public UpdateUserRequest(String fullName, String phoneNumber, String profilePhotoUrl) {
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.profilePhotoUrl = profilePhotoUrl;
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getProfilePhotoUrl() { return profilePhotoUrl; }
    public void setProfilePhotoUrl(String profilePhotoUrl) { this.profilePhotoUrl = profilePhotoUrl; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String fullName;
        private String phoneNumber;
        private String profilePhotoUrl;

        public Builder fullName(String fullName) { this.fullName = fullName; return this; }
        public Builder phoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; return this; }
        public Builder profilePhotoUrl(String profilePhotoUrl) { this.profilePhotoUrl = profilePhotoUrl; return this; }

        public UpdateUserRequest build() { return new UpdateUserRequest(fullName, phoneNumber, profilePhotoUrl); }
    }
}
