package com.nourishlink.food.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public class CreateFoodRequest {

    @NotNull(message = "Restaurant ID is required")
    private UUID restaurantId;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    @NotBlank(message = "Category is required")
    private String category;

    private String cuisine;

    private boolean isVeg = true;

    @NotNull(message = "Quantity in kg is required")
    @Min(value = 1, message = "Quantity must be at least 1 kg")
    private Double quantityKg;

    @NotNull(message = "Servings count is required")
    @Min(value = 1, message = "Servings must be at least 1")
    private Integer servingsCount;

    @NotNull(message = "Expiry hours window is required")
    private Integer expiryHoursLeft;

    private Integer storageTempCelsius = 4;
    private String packagingType = "PACKAGED_CONTAINER";
    private String imageUrl;
    private BigDecimal pricePerKg = BigDecimal.ZERO;

    public CreateFoodRequest() {}

    public CreateFoodRequest(UUID restaurantId, String title, String description, String category, String cuisine,
                             boolean isVeg, Double quantityKg, Integer servingsCount, Integer expiryHoursLeft,
                             Integer storageTempCelsius, String packagingType, String imageUrl, BigDecimal pricePerKg) {
        this.restaurantId = restaurantId;
        this.title = title;
        this.description = description;
        this.category = category;
        this.cuisine = cuisine;
        this.isVeg = isVeg;
        this.quantityKg = quantityKg;
        this.servingsCount = servingsCount;
        this.expiryHoursLeft = expiryHoursLeft;
        if (storageTempCelsius != null) this.storageTempCelsius = storageTempCelsius;
        if (packagingType != null) this.packagingType = packagingType;
        this.imageUrl = imageUrl;
        if (pricePerKg != null) this.pricePerKg = pricePerKg;
    }

    public UUID getRestaurantId() { return restaurantId; }
    public void setRestaurantId(UUID restaurantId) { this.restaurantId = restaurantId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getCuisine() { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }

    public boolean isVeg() { return isVeg; }
    public void setVeg(boolean veg) { isVeg = veg; }

    public Double getQuantityKg() { return quantityKg; }
    public void setQuantityKg(Double quantityKg) { this.quantityKg = quantityKg; }

    public Integer getServingsCount() { return servingsCount; }
    public void setServingsCount(Integer servingsCount) { this.servingsCount = servingsCount; }

    public Integer getExpiryHoursLeft() { return expiryHoursLeft; }
    public void setExpiryHoursLeft(Integer expiryHoursLeft) { this.expiryHoursLeft = expiryHoursLeft; }

    public Integer getStorageTempCelsius() { return storageTempCelsius; }
    public void setStorageTempCelsius(Integer storageTempCelsius) { this.storageTempCelsius = storageTempCelsius; }

    public String getPackagingType() { return packagingType; }
    public void setPackagingType(String packagingType) { this.packagingType = packagingType; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public BigDecimal getPricePerKg() { return pricePerKg; }
    public void setPricePerKg(BigDecimal pricePerKg) { this.pricePerKg = pricePerKg; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID restaurantId;
        private String title;
        private String description;
        private String category;
        private String cuisine;
        private boolean isVeg = true;
        private Double quantityKg;
        private Integer servingsCount;
        private Integer expiryHoursLeft;
        private Integer storageTempCelsius = 4;
        private String packagingType = "PACKAGED_CONTAINER";
        private String imageUrl;
        private BigDecimal pricePerKg = BigDecimal.ZERO;

        public Builder restaurantId(UUID restaurantId) { this.restaurantId = restaurantId; return this; }
        public Builder title(String title) { this.title = title; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder category(String category) { this.category = category; return this; }
        public Builder cuisine(String cuisine) { this.cuisine = cuisine; return this; }
        public Builder isVeg(boolean isVeg) { this.isVeg = isVeg; return this; }
        public Builder quantityKg(Double quantityKg) { this.quantityKg = quantityKg; return this; }
        public Builder servingsCount(Integer servingsCount) { this.servingsCount = servingsCount; return this; }
        public Builder expiryHoursLeft(Integer expiryHoursLeft) { this.expiryHoursLeft = expiryHoursLeft; return this; }
        public Builder storageTempCelsius(Integer storageTempCelsius) { this.storageTempCelsius = storageTempCelsius; return this; }
        public Builder packagingType(String packagingType) { this.packagingType = packagingType; return this; }
        public Builder imageUrl(String imageUrl) { this.imageUrl = imageUrl; return this; }
        public Builder pricePerKg(BigDecimal pricePerKg) { this.pricePerKg = pricePerKg; return this; }

        public CreateFoodRequest build() {
            return new CreateFoodRequest(restaurantId, title, description, category, cuisine, isVeg, quantityKg, servingsCount, expiryHoursLeft, storageTempCelsius, packagingType, imageUrl, pricePerKg);
        }
    }
}
