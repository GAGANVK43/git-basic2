package com.nourishlink.ngo.dto;

import java.time.ZonedDateTime;
import java.util.UUID;

public class NgoResponse {

    private UUID id;
    private UUID userId;
    private String organizationName;
    private String ngoRegistrationNumber;
    private Integer capacityPeople;
    private String address;
    private String city;
    private Double latitude;
    private Double longitude;
    private boolean isVerified;
    private ZonedDateTime createdAt;

    public NgoResponse() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }

    public String getOrganizationName() { return organizationName; }
    public void setOrganizationName(String organizationName) { this.organizationName = organizationName; }

    public String getNgoRegistrationNumber() { return ngoRegistrationNumber; }
    public void setNgoRegistrationNumber(String ngoRegistrationNumber) { this.ngoRegistrationNumber = ngoRegistrationNumber; }

    public Integer getCapacityPeople() { return capacityPeople; }
    public void setCapacityPeople(Integer capacityPeople) { this.capacityPeople = capacityPeople; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public boolean isVerified() { return isVerified; }
    public void setVerified(boolean verified) { isVerified = verified; }

    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID id;
        private UUID userId;
        private String organizationName;
        private String ngoRegistrationNumber;
        private Integer capacityPeople;
        private String address;
        private String city;
        private Double latitude;
        private Double longitude;
        private boolean isVerified;
        private ZonedDateTime createdAt;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder userId(UUID userId) { this.userId = userId; return this; }
        public Builder organizationName(String organizationName) { this.organizationName = organizationName; return this; }
        public Builder ngoRegistrationNumber(String ngoRegistrationNumber) { this.ngoRegistrationNumber = ngoRegistrationNumber; return this; }
        public Builder capacityPeople(Integer capacityPeople) { this.capacityPeople = capacityPeople; return this; }
        public Builder address(String address) { this.address = address; return this; }
        public Builder city(String city) { this.city = city; return this; }
        public Builder latitude(Double latitude) { this.latitude = latitude; return this; }
        public Builder longitude(Double longitude) { this.longitude = longitude; return this; }
        public Builder isVerified(boolean isVerified) { this.isVerified = isVerified; return this; }
        public Builder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }

        public NgoResponse build() {
            NgoResponse resp = new NgoResponse();
            resp.setId(id);
            resp.setUserId(userId);
            resp.setOrganizationName(organizationName);
            resp.setNgoRegistrationNumber(ngoRegistrationNumber);
            resp.setCapacityPeople(capacityPeople);
            resp.setAddress(address);
            resp.setCity(city);
            resp.setLatitude(latitude);
            resp.setLongitude(longitude);
            resp.setVerified(isVerified);
            resp.setCreatedAt(createdAt);
            return resp;
        }
    }
}
