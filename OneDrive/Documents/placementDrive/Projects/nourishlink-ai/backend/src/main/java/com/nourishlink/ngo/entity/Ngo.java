package com.nourishlink.ngo.entity;

import com.nourishlink.common.entity.BaseEntity;
import com.nourishlink.user.entity.User;
import jakarta.persistence.*;

@Entity
@Table(name = "ngos")
public class Ngo extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "organization_name", nullable = false, length = 200)
    private String organizationName;

    @Column(name = "ngo_registration_number", nullable = false, unique = true, length = 100)
    private String ngoRegistrationNumber;

    @Column(name = "capacity_people", nullable = false)
    private Integer capacityPeople;

    @Column(nullable = false, length = 300)
    private String address;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;

    @Column(name = "is_verified", nullable = false)
    private boolean isVerified = false;

    public Ngo() {}

    public Ngo(User user, String organizationName, String ngoRegistrationNumber, Integer capacityPeople,
               String address, String city, Double latitude, Double longitude, boolean isVerified) {
        this.user = user;
        this.organizationName = organizationName;
        this.ngoRegistrationNumber = ngoRegistrationNumber;
        this.capacityPeople = capacityPeople;
        this.address = address;
        this.city = city;
        this.latitude = latitude;
        this.longitude = longitude;
        this.isVerified = isVerified;
    }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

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

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private User user;
        private String organizationName;
        private String ngoRegistrationNumber;
        private Integer capacityPeople;
        private String address;
        private String city;
        private Double latitude;
        private Double longitude;
        private boolean isVerified = false;

        public Builder user(User user) { this.user = user; return this; }
        public Builder organizationName(String organizationName) { this.organizationName = organizationName; return this; }
        public Builder ngoRegistrationNumber(String ngoRegistrationNumber) { this.ngoRegistrationNumber = ngoRegistrationNumber; return this; }
        public Builder capacityPeople(Integer capacityPeople) { this.capacityPeople = capacityPeople; return this; }
        public Builder address(String address) { this.address = address; return this; }
        public Builder city(String city) { this.city = city; return this; }
        public Builder latitude(Double latitude) { this.latitude = latitude; return this; }
        public Builder longitude(Double longitude) { this.longitude = longitude; return this; }
        public Builder isVerified(boolean isVerified) { this.isVerified = isVerified; return this; }

        public Ngo build() {
            return new Ngo(user, organizationName, ngoRegistrationNumber, capacityPeople, address, city, latitude, longitude, isVerified);
        }
    }
}
