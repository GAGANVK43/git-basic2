package com.nourishlink.food.dto;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

public class FoodItemDto {
    private UUID id;
    private UUID restaurantId;
    private String restaurantName;
    private String restaurantAddress;
    private String title;
    private String description;
    private String category;
    private String cuisine;
    private boolean isVeg;
    private Double quantityKg;
    private Integer servingsCount;
    private ZonedDateTime preparedTime;
    private ZonedDateTime expiryTime;
    private Integer storageTempCelsius;
    private String packagingType;
    private String imageUrl;
    private String status;
    private Integer freshnessScore;
    private BigDecimal pricePerKg;
    private ZonedDateTime createdAt;

    public FoodItemDto() {}

    public FoodItemDto(UUID id, UUID restaurantId, String restaurantName, String restaurantAddress, String title,
                       String description, String category, String cuisine, boolean isVeg, Double quantityKg,
                       Integer servingsCount, ZonedDateTime preparedTime, ZonedDateTime expiryTime, Integer storageTempCelsius,
                       String packagingType, String imageUrl, String status, Integer freshnessScore, BigDecimal pricePerKg,
                       ZonedDateTime createdAt) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.restaurantAddress = restaurantAddress;
        this.title = title;
        this.description = description;
        this.category = category;
        this.cuisine = cuisine;
        this.isVeg = isVeg;
        this.quantityKg = quantityKg;
        this.servingsCount = servingsCount;
        this.preparedTime = preparedTime;
        this.expiryTime = expiryTime;
        this.storageTempCelsius = storageTempCelsius;
        this.packagingType = packagingType;
        this.imageUrl = imageUrl;
        this.status = status;
        this.freshnessScore = freshnessScore;
        this.pricePerKg = pricePerKg;
        this.createdAt = createdAt;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getRestaurantId() { return restaurantId; }
    public void setRestaurantId(UUID restaurantId) { this.restaurantId = restaurantId; }

    public String getRestaurantName() { return restaurantName; }
    public void setRestaurantName(String restaurantName) { this.restaurantName = restaurantName; }

    public String getRestaurantAddress() { return restaurantAddress; }
    public void setRestaurantAddress(String restaurantAddress) { this.restaurantAddress = restaurantAddress; }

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

    public ZonedDateTime getPreparedTime() { return preparedTime; }
    public void setPreparedTime(ZonedDateTime preparedTime) { this.preparedTime = preparedTime; }

    public ZonedDateTime getExpiryTime() { return expiryTime; }
    public void setExpiryTime(ZonedDateTime expiryTime) { this.expiryTime = expiryTime; }

    public Integer getStorageTempCelsius() { return storageTempCelsius; }
    public void setStorageTempCelsius(Integer storageTempCelsius) { this.storageTempCelsius = storageTempCelsius; }

    public String getPackagingType() { return packagingType; }
    public void setPackagingType(String packagingType) { this.packagingType = packagingType; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getFreshnessScore() { return freshnessScore; }
    public void setFreshnessScore(Integer freshnessScore) { this.freshnessScore = freshnessScore; }

    public BigDecimal getPricePerKg() { return pricePerKg; }
    public void setPricePerKg(BigDecimal pricePerKg) { this.pricePerKg = pricePerKg; }

    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID id;
        private UUID restaurantId;
        private String restaurantName;
        private String restaurantAddress;
        private String title;
        private String description;
        private String category;
        private String cuisine;
        private boolean isVeg;
        private Double quantityKg;
        private Integer servingsCount;
        private ZonedDateTime preparedTime;
        private ZonedDateTime expiryTime;
        private Integer storageTempCelsius;
        private String packagingType;
        private String imageUrl;
        private String status;
        private Integer freshnessScore;
        private BigDecimal pricePerKg;
        private ZonedDateTime createdAt;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder restaurantId(UUID restaurantId) { this.restaurantId = restaurantId; return this; }
        public Builder restaurantName(String restaurantName) { this.restaurantName = restaurantName; return this; }
        public Builder restaurantAddress(String restaurantAddress) { this.restaurantAddress = restaurantAddress; return this; }
        public Builder title(String title) { this.title = title; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder category(String category) { this.category = category; return this; }
        public Builder cuisine(String cuisine) { this.cuisine = cuisine; return this; }
        public Builder isVeg(boolean isVeg) { this.isVeg = isVeg; return this; }
        public Builder quantityKg(Double quantityKg) { this.quantityKg = quantityKg; return this; }
        public Builder servingsCount(Integer servingsCount) { this.servingsCount = servingsCount; return this; }
        public Builder preparedTime(ZonedDateTime preparedTime) { this.preparedTime = preparedTime; return this; }
        public Builder expiryTime(ZonedDateTime expiryTime) { this.expiryTime = expiryTime; return this; }
        public Builder storageTempCelsius(Integer storageTempCelsius) { this.storageTempCelsius = storageTempCelsius; return this; }
        public Builder packagingType(String packagingType) { this.packagingType = packagingType; return this; }
        public Builder imageUrl(String imageUrl) { this.imageUrl = imageUrl; return this; }
        public Builder status(String status) { this.status = status; return this; }
        public Builder freshnessScore(Integer freshnessScore) { this.freshnessScore = freshnessScore; return this; }
        public Builder pricePerKg(BigDecimal pricePerKg) { this.pricePerKg = pricePerKg; return this; }
        public Builder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }

        public FoodItemDto build() {
            return new FoodItemDto(id, restaurantId, restaurantName, restaurantAddress, title, description, category, cuisine, isVeg, quantityKg, servingsCount, preparedTime, expiryTime, storageTempCelsius, packagingType, imageUrl, status, freshnessScore, pricePerKg, createdAt);
        }
    }
}
