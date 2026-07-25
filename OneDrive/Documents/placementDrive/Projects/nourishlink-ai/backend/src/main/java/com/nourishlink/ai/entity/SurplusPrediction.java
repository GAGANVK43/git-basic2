package com.nourishlink.ai.entity;

import com.nourishlink.restaurant.entity.Restaurant;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "surplus_predictions")
public class SurplusPrediction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;

    @Column(name = "food_category", nullable = false)
    private String foodCategory;

    @Column(name = "predicted_quantity_kg", nullable = false)
    private Double predictedQuantityKg;

    @Column(name = "confidence_score", nullable = false)
    private Double confidenceScore;

    @Column(name = "recommended_price_per_kg", precision = 10, scale = 2)
    private BigDecimal recommendedPricePerKg;

    @Column(name = "predicted_expiry_time")
    private ZonedDateTime predictedExpiryTime;

    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @Version
    private Long version;

    public SurplusPrediction() {}

    public SurplusPrediction(UUID id, Restaurant restaurant, String foodCategory, Double predictedQuantityKg, Double confidenceScore, BigDecimal recommendedPricePerKg, ZonedDateTime predictedExpiryTime, ZonedDateTime createdAt, Long version) {
        this.id = id;
        this.restaurant = restaurant;
        this.foodCategory = foodCategory;
        this.predictedQuantityKg = predictedQuantityKg;
        this.confidenceScore = confidenceScore;
        this.recommendedPricePerKg = recommendedPricePerKg;
        this.predictedExpiryTime = predictedExpiryTime;
        this.createdAt = createdAt;
        this.version = version;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = ZonedDateTime.now();
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private Restaurant restaurant;
        private String foodCategory;
        private Double predictedQuantityKg;
        private Double confidenceScore;
        private BigDecimal recommendedPricePerKg;
        private ZonedDateTime predictedExpiryTime;
        private ZonedDateTime createdAt;
        private Long version;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder restaurant(Restaurant restaurant) { this.restaurant = restaurant; return this; }
        public Builder foodCategory(String foodCategory) { this.foodCategory = foodCategory; return this; }
        public Builder predictedQuantityKg(Double predictedQuantityKg) { this.predictedQuantityKg = predictedQuantityKg; return this; }
        public Builder confidenceScore(Double confidenceScore) { this.confidenceScore = confidenceScore; return this; }
        public Builder recommendedPricePerKg(BigDecimal recommendedPricePerKg) { this.recommendedPricePerKg = recommendedPricePerKg; return this; }
        public Builder predictedExpiryTime(ZonedDateTime predictedExpiryTime) { this.predictedExpiryTime = predictedExpiryTime; return this; }
        public Builder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder version(Long version) { this.version = version; return this; }

        public SurplusPrediction build() {
            return new SurplusPrediction(id, restaurant, foodCategory, predictedQuantityKg, confidenceScore, recommendedPricePerKg, predictedExpiryTime, createdAt, version);
        }
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public Restaurant getRestaurant() { return restaurant; }
    public void setRestaurant(Restaurant restaurant) { this.restaurant = restaurant; }
    public String getFoodCategory() { return foodCategory; }
    public void setFoodCategory(String foodCategory) { this.foodCategory = foodCategory; }
    public Double getPredictedQuantityKg() { return predictedQuantityKg; }
    public void setPredictedQuantityKg(Double predictedQuantityKg) { this.predictedQuantityKg = predictedQuantityKg; }
    public Double getConfidenceScore() { return confidenceScore; }
    public void setConfidenceScore(Double confidenceScore) { this.confidenceScore = confidenceScore; }
    public BigDecimal getRecommendedPricePerKg() { return recommendedPricePerKg; }
    public void setRecommendedPricePerKg(BigDecimal recommendedPricePerKg) { this.recommendedPricePerKg = recommendedPricePerKg; }
    public ZonedDateTime getPredictedExpiryTime() { return predictedExpiryTime; }
    public void setPredictedExpiryTime(ZonedDateTime predictedExpiryTime) { this.predictedExpiryTime = predictedExpiryTime; }
    public ZonedDateTime getCreatedAt() { return createdAt; }
    public Long getVersion() { return version; }
}
