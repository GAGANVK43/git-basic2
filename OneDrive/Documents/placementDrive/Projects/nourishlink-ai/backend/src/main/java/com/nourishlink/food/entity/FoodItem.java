package com.nourishlink.food.entity;

import com.nourishlink.common.entity.BaseEntity;
import com.nourishlink.restaurant.entity.Restaurant;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

@Entity
@Table(name = "food_items")
public class FoodItem extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, length = 100)
    private String category;

    @Column(length = 100)
    private String cuisine;

    @Column(name = "is_veg", nullable = false)
    private boolean isVeg = true;

    @Column(name = "quantity_kg", nullable = false)
    private Double quantityKg;

    @Column(name = "servings_count", nullable = false)
    private Integer servingsCount;

    @Column(name = "prepared_time", nullable = false)
    private ZonedDateTime preparedTime;

    @Column(name = "expiry_time", nullable = false)
    private ZonedDateTime expiryTime;

    @Column(name = "storage_temp_celsius")
    private Integer storageTempCelsius = 4;

    @Column(name = "packaging_type", length = 100)
    private String packagingType = "PACKAGED_CONTAINER";

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column(length = 50, nullable = false)
    private String status = "AVAILABLE";

    @Column(name = "freshness_score")
    private Integer freshnessScore = 95;

    @Column(name = "price_per_kg", precision = 10, scale = 2)
    private BigDecimal pricePerKg = BigDecimal.ZERO;

    public FoodItem() {}

    public FoodItem(Restaurant restaurant, String title, String description, String category, String cuisine,
                    boolean isVeg, Double quantityKg, Integer servingsCount, ZonedDateTime preparedTime,
                    ZonedDateTime expiryTime, Integer storageTempCelsius, String packagingType, String imageUrl,
                    String status, Integer freshnessScore, BigDecimal pricePerKg) {
        this.restaurant = restaurant;
        this.title = title;
        this.description = description;
        this.category = category;
        this.cuisine = cuisine;
        this.isVeg = isVeg;
        this.quantityKg = quantityKg;
        this.servingsCount = servingsCount;
        this.preparedTime = preparedTime;
        this.expiryTime = expiryTime;
        if (storageTempCelsius != null) this.storageTempCelsius = storageTempCelsius;
        if (packagingType != null) this.packagingType = packagingType;
        this.imageUrl = imageUrl;
        if (status != null) this.status = status;
        if (freshnessScore != null) this.freshnessScore = freshnessScore;
        if (pricePerKg != null) this.pricePerKg = pricePerKg;
    }

    public Restaurant getRestaurant() { return restaurant; }
    public void setRestaurant(Restaurant restaurant) { this.restaurant = restaurant; }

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

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Restaurant restaurant;
        private String title;
        private String description;
        private String category;
        private String cuisine;
        private boolean isVeg = true;
        private Double quantityKg;
        private Integer servingsCount;
        private ZonedDateTime preparedTime;
        private ZonedDateTime expiryTime;
        private Integer storageTempCelsius = 4;
        private String packagingType = "PACKAGED_CONTAINER";
        private String imageUrl;
        private String status = "AVAILABLE";
        private Integer freshnessScore = 95;
        private BigDecimal pricePerKg = BigDecimal.ZERO;

        public Builder restaurant(Restaurant restaurant) { this.restaurant = restaurant; return this; }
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

        public FoodItem build() {
            return new FoodItem(restaurant, title, description, category, cuisine, isVeg, quantityKg, servingsCount, preparedTime, expiryTime, storageTempCelsius, packagingType, imageUrl, status, freshnessScore, pricePerKg);
        }
    }
}
