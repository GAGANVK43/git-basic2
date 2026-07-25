package com.nourishlink.ngo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateNgoRequest {

    @NotBlank(message = "Organization name is required")
    private String organizationName;

    @NotBlank(message = "NGO registration number is required")
    private String ngoRegistrationNumber;

    @NotNull(message = "Capacity is required")
    @Min(value = 10, message = "Minimum beneficiary capacity is 10 people")
    private Integer capacityPeople;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "City is required")
    private String city;

    @NotNull(message = "Latitude is required")
    private Double latitude;

    @NotNull(message = "Longitude is required")
    private Double longitude;

    public CreateNgoRequest() {}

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
}
