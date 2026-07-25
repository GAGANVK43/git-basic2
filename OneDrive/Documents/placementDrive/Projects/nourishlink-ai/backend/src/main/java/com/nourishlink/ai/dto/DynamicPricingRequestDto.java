package com.nourishlink.ai.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

public class DynamicPricingRequestDto {

    @NotNull(message = "Base price per kg is required")
    @DecimalMin(value = "0.00", message = "Base price must be non-negative")
    private BigDecimal basePricePerKg;

    @NotNull(message = "Prepared time is required")
    private ZonedDateTime preparedTime;

    @NotNull(message = "Expiry time is required")
    private ZonedDateTime expiryTime;

    public DynamicPricingRequestDto() {}

    public DynamicPricingRequestDto(BigDecimal basePricePerKg, ZonedDateTime preparedTime, ZonedDateTime expiryTime) {
        this.basePricePerKg = basePricePerKg;
        this.preparedTime = preparedTime;
        this.expiryTime = expiryTime;
    }

    public BigDecimal getBasePricePerKg() { return basePricePerKg; }
    public void setBasePricePerKg(BigDecimal basePricePerKg) { this.basePricePerKg = basePricePerKg; }
    public ZonedDateTime getPreparedTime() { return preparedTime; }
    public void setPreparedTime(ZonedDateTime preparedTime) { this.preparedTime = preparedTime; }
    public ZonedDateTime getExpiryTime() { return expiryTime; }
    public void setExpiryTime(ZonedDateTime expiryTime) { this.expiryTime = expiryTime; }
}
