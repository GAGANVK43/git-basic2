package com.nourishlink.restaurant.entity;

import com.nourishlink.common.entity.BaseEntity;
import com.nourishlink.user.entity.User;
import jakarta.persistence.*;

@Entity
@Table(name = "restaurants")
public class Restaurant extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(name = "fssai_license", nullable = false, unique = true, length = 50)
    private String fssaiLicense;

    @Column(name = "gst_number", length = 50)
    private String gstNumber;

    @Column(nullable = false, length = 300)
    private String address;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(nullable = false, length = 100)
    private String state;

    @Column(nullable = false, length = 20)
    private String pincode;

    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;

    @Column(name = "contact_phone", nullable = false, length = 20)
    private String contactPhone;

    @Column(name = "is_verified", nullable = false)
    private boolean isVerified = false;

    @Column(nullable = false)
    private Double rating = 5.0;

    public Restaurant() {}

    public Restaurant(User owner, String name, String fssaiLicense, String gstNumber, String address,
                      String city, String state, String pincode, Double latitude, Double longitude,
                      String contactPhone, boolean isVerified, Double rating) {
        this.owner = owner;
        this.name = name;
        this.fssaiLicense = fssaiLicense;
        this.gstNumber = gstNumber;
        this.address = address;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
        this.latitude = latitude;
        this.longitude = longitude;
        this.contactPhone = contactPhone;
        this.isVerified = isVerified;
        if (rating != null) this.rating = rating;
    }

    public User getOwner() { return owner; }
    public void setOwner(User owner) { this.owner = owner; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getFssaiLicense() { return fssaiLicense; }
    public void setFssaiLicense(String fssaiLicense) { this.fssaiLicense = fssaiLicense; }

    public String getGstNumber() { return gstNumber; }
    public void setGstNumber(String gstNumber) { this.gstNumber = gstNumber; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }

    public boolean isVerified() { return isVerified; }
    public void setVerified(boolean verified) { isVerified = verified; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private User owner;
        private String name;
        private String fssaiLicense;
        private String gstNumber;
        private String address;
        private String city;
        private String state;
        private String pincode;
        private Double latitude;
        private Double longitude;
        private String contactPhone;
        private boolean isVerified = false;
        private Double rating = 5.0;

        public Builder owner(User owner) { this.owner = owner; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder fssaiLicense(String fssaiLicense) { this.fssaiLicense = fssaiLicense; return this; }
        public Builder gstNumber(String gstNumber) { this.gstNumber = gstNumber; return this; }
        public Builder address(String address) { this.address = address; return this; }
        public Builder city(String city) { this.city = city; return this; }
        public Builder state(String state) { this.state = state; return this; }
        public Builder pincode(String pincode) { this.pincode = pincode; return this; }
        public Builder latitude(Double latitude) { this.latitude = latitude; return this; }
        public Builder longitude(Double longitude) { this.longitude = longitude; return this; }
        public Builder contactPhone(String contactPhone) { this.contactPhone = contactPhone; return this; }
        public Builder isVerified(boolean isVerified) { this.isVerified = isVerified; return this; }
        public Builder rating(Double rating) { this.rating = rating; return this; }

        public Restaurant build() {
            return new Restaurant(owner, name, fssaiLicense, gstNumber, address, city, state, pincode, latitude, longitude, contactPhone, isVerified, rating);
        }
    }
}
