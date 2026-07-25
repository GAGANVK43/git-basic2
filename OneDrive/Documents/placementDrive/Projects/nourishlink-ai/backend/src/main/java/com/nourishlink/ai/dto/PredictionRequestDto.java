package com.nourishlink.ai.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public class PredictionRequestDto {

    @NotNull(message = "Restaurant ID is required")
    private UUID restaurantId;

    @NotBlank(message = "Food category is required")
    private String foodCategory;

    private Integer estimatedDailyServings;

    public PredictionRequestDto() {}

    public PredictionRequestDto(UUID restaurantId, String foodCategory, Integer estimatedDailyServings) {
        this.restaurantId = restaurantId;
        this.foodCategory = foodCategory;
        this.estimatedDailyServings = estimatedDailyServings;
    }

    public UUID getRestaurantId() { return restaurantId; }
    public void setRestaurantId(UUID restaurantId) { this.restaurantId = restaurantId; }
    public String getFoodCategory() { return foodCategory; }
    public void setFoodCategory(String foodCategory) { this.foodCategory = foodCategory; }
    public Integer getEstimatedDailyServings() { return estimatedDailyServings; }
    public void setEstimatedDailyServings(Integer estimatedDailyServings) { this.estimatedDailyServings = estimatedDailyServings; }
}
