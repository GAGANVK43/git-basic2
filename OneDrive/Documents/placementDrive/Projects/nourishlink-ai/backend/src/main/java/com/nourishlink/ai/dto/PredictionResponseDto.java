package com.nourishlink.ai.dto;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

public class PredictionResponseDto {

    private UUID id;
    private UUID restaurantId;
    private String restaurantName;
    private String foodCategory;
    private Double predictedQuantityKg;
    private Double confidenceScore;
    private BigDecimal recommendedPricePerKg;
    private ZonedDateTime predictedExpiryTime;
    private ZonedDateTime createdAt;

    public PredictionResponseDto() {}

    public PredictionResponseDto(UUID id, UUID restaurantId, String restaurantName, String foodCategory, Double predictedQuantityKg, Double confidenceScore, BigDecimal recommendedPricePerKg, ZonedDateTime predictedExpiryTime, ZonedDateTime createdAt) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.foodCategory = foodCategory;
        this.predictedQuantityKg = predictedQuantityKg;
        this.confidenceScore = confidenceScore;
        this.recommendedPricePerKg = recommendedPricePerKg;
        this.predictedExpiryTime = predictedExpiryTime;
        this.createdAt = createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private UUID restaurantId;
        private String restaurantName;
        private String foodCategory;
        private Double predictedQuantityKg;
        private Double confidenceScore;
        private BigDecimal recommendedPricePerKg;
        private ZonedDateTime predictedExpiryTime;
        private ZonedDateTime createdAt;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder restaurantId(UUID restaurantId) { this.restaurantId = restaurantId; return this; }
        public Builder restaurantName(String restaurantName) { this.restaurantName = restaurantName; return this; }
        public Builder foodCategory(String foodCategory) { this.foodCategory = foodCategory; return this; }
        public Builder predictedQuantityKg(Double predictedQuantityKg) { this.predictedQuantityKg = predictedQuantityKg; return this; }
        public Builder confidenceScore(Double confidenceScore) { this.confidenceScore = confidenceScore; return this; }
        public Builder recommendedPricePerKg(BigDecimal recommendedPricePerKg) { this.recommendedPricePerKg = recommendedPricePerKg; return this; }
        public Builder predictedExpiryTime(ZonedDateTime predictedExpiryTime) { this.predictedExpiryTime = predictedExpiryTime; return this; }
        public Builder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }

        public PredictionResponseDto build() {
            return new PredictionResponseDto(id, restaurantId, restaurantName, foodCategory, predictedQuantityKg, confidenceScore, recommendedPricePerKg, predictedExpiryTime, createdAt);
        }
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getRestaurantId() { return restaurantId; }
    public void setRestaurantId(UUID restaurantId) { this.restaurantId = restaurantId; }
    public String getRestaurantName() { return restaurantName; }
    public void setRestaurantName(String restaurantName) { this.restaurantName = restaurantName; }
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
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }
}
