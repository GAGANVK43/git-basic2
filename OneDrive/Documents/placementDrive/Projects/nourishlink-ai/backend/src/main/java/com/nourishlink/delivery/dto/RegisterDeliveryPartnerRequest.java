package com.nourishlink.delivery.dto;

import jakarta.validation.constraints.NotBlank;

public class RegisterDeliveryPartnerRequest {

    @NotBlank(message = "Vehicle type is required (BICYCLE, MOTORCYCLE, CAR, VAN)")
    private String vehicleType;

    private String vehicleNumber;
    private String drivingLicenseNumber;
    private Double initialLatitude;
    private Double initialLongitude;

    public RegisterDeliveryPartnerRequest() {}

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }
    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }
    public String getDrivingLicenseNumber() { return drivingLicenseNumber; }
    public void setDrivingLicenseNumber(String drivingLicenseNumber) { this.drivingLicenseNumber = drivingLicenseNumber; }
    public Double getInitialLatitude() { return initialLatitude; }
    public void setInitialLatitude(Double initialLatitude) { this.initialLatitude = initialLatitude; }
    public Double getInitialLongitude() { return initialLongitude; }
    public void setInitialLongitude(Double initialLongitude) { this.initialLongitude = initialLongitude; }
}
