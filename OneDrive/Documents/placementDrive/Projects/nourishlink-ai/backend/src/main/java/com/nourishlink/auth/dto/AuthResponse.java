package com.nourishlink.auth.dto;

import java.util.List;
import java.util.UUID;

public class AuthResponse {
    private UUID userId;
    private String fullName;
    private String email;
    private String phoneNumber;
    private List<String> roles;
    private String accessToken;
    private String refreshToken;
    private String tokenType;

    public AuthResponse() {}

    public AuthResponse(UUID userId, String fullName, String email, String phoneNumber, List<String> roles, String accessToken, String refreshToken, String tokenType) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.roles = roles;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.tokenType = tokenType;
    }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public List<String> getRoles() { return roles; }
    public void setRoles(List<String> roles) { this.roles = roles; }

    public String getAccessToken() { return accessToken; }
    public void setAccessToken(String accessToken) { this.accessToken = accessToken; }

    public String getRefreshToken() { return refreshToken; }
    public void setRefreshToken(String refreshToken) { this.refreshToken = refreshToken; }

    public String getTokenType() { return tokenType; }
    public void setTokenType(String tokenType) { this.tokenType = tokenType; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID userId;
        private String fullName;
        private String email;
        private String phoneNumber;
        private List<String> roles;
        private String accessToken;
        private String refreshToken;
        private String tokenType = "Bearer";

        public Builder userId(UUID userId) { this.userId = userId; return this; }
        public Builder fullName(String fullName) { this.fullName = fullName; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder phoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; return this; }
        public Builder roles(List<String> roles) { this.roles = roles; return this; }
        public Builder accessToken(String accessToken) { this.accessToken = accessToken; return this; }
        public Builder refreshToken(String refreshToken) { this.refreshToken = refreshToken; return this; }
        public Builder tokenType(String tokenType) { this.tokenType = tokenType; return this; }

        public AuthResponse build() {
            return new AuthResponse(userId, fullName, email, phoneNumber, roles, accessToken, refreshToken, tokenType);
        }
    }
}
