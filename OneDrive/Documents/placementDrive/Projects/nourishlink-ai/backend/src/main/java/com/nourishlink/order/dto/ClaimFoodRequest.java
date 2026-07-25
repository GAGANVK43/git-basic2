package com.nourishlink.order.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public class ClaimFoodRequest {

    @NotNull(message = "Food item ID is required")
    private UUID foodItemId;

    private String specialInstructions;

    public ClaimFoodRequest() {}

    public UUID getFoodItemId() { return foodItemId; }
    public void setFoodItemId(UUID foodItemId) { this.foodItemId = foodItemId; }

    public String getSpecialInstructions() { return specialInstructions; }
    public void setSpecialInstructions(String specialInstructions) { this.specialInstructions = specialInstructions; }
}
