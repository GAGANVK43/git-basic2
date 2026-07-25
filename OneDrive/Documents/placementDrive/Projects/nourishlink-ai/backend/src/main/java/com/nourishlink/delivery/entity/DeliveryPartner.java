package com.nourishlink.delivery.entity;

import com.nourishlink.user.entity.User;
import jakarta.persistence.*;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "delivery_partners")
public class DeliveryPartner {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "vehicle_type", nullable = false)
    private String vehicleType;

    @Column(name = "vehicle_number")
    private String vehicleNumber;

    @Column(name = "driving_license_number")
    private String drivingLicenseNumber;

    @Column(name = "is_available", nullable = false)
    private Boolean isAvailable = true;

    @Column(name = "current_latitude")
    private Double currentLatitude;

    @Column(name = "current_longitude")
    private Double currentLongitude;

    @Column(name = "last_location_update")
    private ZonedDateTime lastLocationUpdate;

    @Column(nullable = false)
    private Double rating = 5.0;

    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private ZonedDateTime updatedAt;

    @Version
    private Long version;

    public DeliveryPartner() {}

    public DeliveryPartner(UUID id, User user, String vehicleType, String vehicleNumber, String drivingLicenseNumber, Boolean isAvailable, Double currentLatitude, Double currentLongitude, ZonedDateTime lastLocationUpdate, Double rating, ZonedDateTime createdAt, ZonedDateTime updatedAt, Long version) {
        this.id = id;
        this.user = user;
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
        this.drivingLicenseNumber = drivingLicenseNumber;
        this.isAvailable = isAvailable != null ? isAvailable : true;
        this.currentLatitude = currentLatitude;
        this.currentLongitude = currentLongitude;
        this.lastLocationUpdate = lastLocationUpdate;
        this.rating = rating != null ? rating : 5.0;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.version = version;
    }

    @PrePersist
    protected void onCreate() {
        ZonedDateTime now = ZonedDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = ZonedDateTime.now();
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private User user;
        private String vehicleType;
        private String vehicleNumber;
        private String drivingLicenseNumber;
        private Boolean isAvailable = true;
        private Double currentLatitude;
        private Double currentLongitude;
        private ZonedDateTime lastLocationUpdate;
        private Double rating = 5.0;
        private ZonedDateTime createdAt;
        private ZonedDateTime updatedAt;
        private Long version;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder user(User user) { this.user = user; return this; }
        public Builder vehicleType(String vehicleType) { this.vehicleType = vehicleType; return this; }
        public Builder vehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; return this; }
        public Builder drivingLicenseNumber(String drivingLicenseNumber) { this.drivingLicenseNumber = drivingLicenseNumber; return this; }
        public Builder isAvailable(Boolean isAvailable) { this.isAvailable = isAvailable; return this; }
        public Builder currentLatitude(Double currentLatitude) { this.currentLatitude = currentLatitude; return this; }
        public Builder currentLongitude(Double currentLongitude) { this.currentLongitude = currentLongitude; return this; }
        public Builder lastLocationUpdate(ZonedDateTime lastLocationUpdate) { this.lastLocationUpdate = lastLocationUpdate; return this; }
        public Builder rating(Double rating) { this.rating = rating; return this; }
        public Builder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(ZonedDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public Builder version(Long version) { this.version = version; return this; }

        public DeliveryPartner build() {
            return new DeliveryPartner(id, user, vehicleType, vehicleNumber, drivingLicenseNumber, isAvailable, currentLatitude, currentLongitude, lastLocationUpdate, rating, createdAt, updatedAt, version);
        }
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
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
    public ZonedDateTime getUpdatedAt() { return updatedAt; }
    public Long getVersion() { return version; }
}
