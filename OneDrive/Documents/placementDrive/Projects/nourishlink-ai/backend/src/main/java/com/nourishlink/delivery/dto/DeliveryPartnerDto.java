package com.nourishlink.delivery.dto;

import java.time.ZonedDateTime;
import java.util.UUID;

public class DeliveryPartnerDto {

    private UUID id;
    private UUID userId;
    private String fullName;
    private String phoneNumber;
    private String vehicleType;
    private String vehicleNumber;
    private String drivingLicenseNumber;
    private Boolean isAvailable;
    private Double currentLatitude;
    private Double currentLongitude;
    private ZonedDateTime lastLocationUpdate;
    private Double rating;
    private ZonedDateTime createdAt;

    public DeliveryPartnerDto() {}

    public DeliveryPartnerDto(UUID id, UUID userId, String fullName, String phoneNumber, String vehicleType, String vehicleNumber, String drivingLicenseNumber, Boolean isAvailable, Double currentLatitude, Double currentLongitude, ZonedDateTime lastLocationUpdate, Double rating, ZonedDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
        this.drivingLicenseNumber = drivingLicenseNumber;
        this.isAvailable = isAvailable;
        this.currentLatitude = currentLatitude;
        this.currentLongitude = currentLongitude;
        this.lastLocationUpdate = lastLocationUpdate;
        this.rating = rating;
        this.createdAt = createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private UUID userId;
        private String fullName;
        private String phoneNumber;
        private String vehicleType;
        private String vehicleNumber;
        private String drivingLicenseNumber;
        private Boolean isAvailable;
        private Double currentLatitude;
        private Double currentLongitude;
        private ZonedDateTime lastLocationUpdate;
        private Double rating;
        private ZonedDateTime createdAt;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder userId(UUID userId) { this.userId = userId; return this; }
        public Builder fullName(String fullName) { this.fullName = fullName; return this; }
        public Builder phoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; return this; }
        public Builder vehicleType(String vehicleType) { this.vehicleType = vehicleType; return this; }
        public Builder vehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; return this; }
        public Builder drivingLicenseNumber(String drivingLicenseNumber) { this.drivingLicenseNumber = drivingLicenseNumber; return this; }
        public Builder isAvailable(Boolean isAvailable) { this.isAvailable = isAvailable; return this; }
        public Builder currentLatitude(Double currentLatitude) { this.currentLatitude = currentLatitude; return this; }
        public Builder currentLongitude(Double currentLongitude) { this.currentLongitude = currentLongitude; return this; }
        public Builder lastLocationUpdate(ZonedDateTime lastLocationUpdate) { this.lastLocationUpdate = lastLocationUpdate; return this; }
        public Builder rating(Double rating) { this.rating = rating; return this; }
        public Builder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }

        public DeliveryPartnerDto build() {
            return new DeliveryPartnerDto(id, userId, fullName, phoneNumber, vehicleType, vehicleNumber, drivingLicenseNumber, isAvailable, currentLatitude, currentLongitude, lastLocationUpdate, rating, createdAt);
        }
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }
    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }
    public String getDrivingLicenseNumber() { return drivingLicenseNumber; }
    public void setDrivingLicenseNumber(String drivingLicenseNumber) { this.drivingLicenseNumber = drivingLicenseNumber; }
    public Boolean getIsAvailable() { return isAvailable; }
    public void setIsAvailable(Boolean isAvailable) { this.isAvailable = isAvailable; }
    public Double getCurrentLatitude() { return currentLatitude; }
    public void setCurrentLatitude(Double currentLatitude) { this.currentLatitude = currentLatitude; }
    public Double getCurrentLongitude() { return currentLongitude; }
    public void setCurrentLongitude(Double currentLongitude) { this.currentLongitude = currentLongitude; }
    public ZonedDateTime getLastLocationUpdate() { return lastLocationUpdate; }
    public void setLastLocationUpdate(ZonedDateTime lastLocationUpdate) { this.lastLocationUpdate = lastLocationUpdate; }
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }
}
