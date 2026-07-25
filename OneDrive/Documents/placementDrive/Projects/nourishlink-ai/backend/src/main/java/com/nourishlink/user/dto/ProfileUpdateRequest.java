package com.nourishlink.user.dto;

import jakarta.validation.constraints.Size;

public class ProfileUpdateRequest {

    @Size(min = 2, max = 150, message = "Full name must be between 2 and 150 characters")
    private String fullName;

    private String profilePhotoUrl;

    public ProfileUpdateRequest() {}

    public ProfileUpdateRequest(String fullName, String profilePhotoUrl) {
        this.fullName = fullName;
        this.profilePhotoUrl = profilePhotoUrl;
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getProfilePhotoUrl() { return profilePhotoUrl; }
    public void setProfilePhotoUrl(String profilePhotoUrl) { this.profilePhotoUrl = profilePhotoUrl; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String fullName;
        private String profilePhotoUrl;

        public Builder fullName(String fullName) { this.fullName = fullName; return this; }
        public Builder profilePhotoUrl(String profilePhotoUrl) { this.profilePhotoUrl = profilePhotoUrl; return this; }

        public ProfileUpdateRequest build() { return new ProfileUpdateRequest(fullName, profilePhotoUrl); }
    }
}
