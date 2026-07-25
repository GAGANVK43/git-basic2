package com.nourishlink.order.dto;

import java.time.ZonedDateTime;
import java.util.UUID;

public class OrderDto {

    private UUID id;
    private UUID foodItemId;
    private String foodTitle;
    private String foodCategory;
    private Double quantityKg;
    private Integer estimatedServings;
    private UUID restaurantId;
    private String restaurantName;
    private String restaurantAddress;
    private UUID ngoId;
    private String ngoName;
    private String orderStatus;
    private String pickupVerificationQr;
    private String deliveryVerificationQr;
    private ZonedDateTime estimatedDeliveryTime;
    private ZonedDateTime actualDeliveryTime;
    private ZonedDateTime createdAt;

    public OrderDto() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getFoodItemId() { return foodItemId; }
    public void setFoodItemId(UUID foodItemId) { this.foodItemId = foodItemId; }

    public String getFoodTitle() { return foodTitle; }
    public void setFoodTitle(String foodTitle) { this.foodTitle = foodTitle; }

    public String getFoodCategory() { return foodCategory; }
    public void setFoodCategory(String foodCategory) { this.foodCategory = foodCategory; }

    public Double getQuantityKg() { return quantityKg; }
    public void setQuantityKg(Double quantityKg) { this.quantityKg = quantityKg; }

    public Integer getEstimatedServings() { return estimatedServings; }
    public void setEstimatedServings(Integer estimatedServings) { this.estimatedServings = estimatedServings; }

    public UUID getRestaurantId() { return restaurantId; }
    public void setRestaurantId(UUID restaurantId) { this.restaurantId = restaurantId; }

    public String getRestaurantName() { return restaurantName; }
    public void setRestaurantName(String restaurantName) { this.restaurantName = restaurantName; }

    public String getRestaurantAddress() { return restaurantAddress; }
    public void setRestaurantAddress(String restaurantAddress) { this.restaurantAddress = restaurantAddress; }

    public UUID getNgoId() { return ngoId; }
    public void setNgoId(UUID ngoId) { this.ngoId = ngoId; }

    public String getNgoName() { return ngoName; }
    public void setNgoName(String ngoName) { this.ngoName = ngoName; }

    public String getOrderStatus() { return orderStatus; }
    public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }

    public String getPickupVerificationQr() { return pickupVerificationQr; }
    public void setPickupVerificationQr(String pickupVerificationQr) { this.pickupVerificationQr = pickupVerificationQr; }

    public String getDeliveryVerificationQr() { return deliveryVerificationQr; }
    public void setDeliveryVerificationQr(String deliveryVerificationQr) { this.deliveryVerificationQr = deliveryVerificationQr; }

    public ZonedDateTime getEstimatedDeliveryTime() { return estimatedDeliveryTime; }
    public void setEstimatedDeliveryTime(ZonedDateTime estimatedDeliveryTime) { this.estimatedDeliveryTime = estimatedDeliveryTime; }

    public ZonedDateTime getActualDeliveryTime() { return actualDeliveryTime; }
    public void setActualDeliveryTime(ZonedDateTime actualDeliveryTime) { this.actualDeliveryTime = actualDeliveryTime; }

    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID id;
        private UUID foodItemId;
        private String foodTitle;
        private String foodCategory;
        private Double quantityKg;
        private Integer estimatedServings;
        private UUID restaurantId;
        private String restaurantName;
        private String restaurantAddress;
        private UUID ngoId;
        private String ngoName;
        private String orderStatus;
        private String pickupVerificationQr;
        private String deliveryVerificationQr;
        private ZonedDateTime estimatedDeliveryTime;
        private ZonedDateTime actualDeliveryTime;
        private ZonedDateTime createdAt;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder foodItemId(UUID foodItemId) { this.foodItemId = foodItemId; return this; }
        public Builder foodTitle(String foodTitle) { this.foodTitle = foodTitle; return this; }
        public Builder foodCategory(String foodCategory) { this.foodCategory = foodCategory; return this; }
        public Builder quantityKg(Double quantityKg) { this.quantityKg = quantityKg; return this; }
        public Builder estimatedServings(Integer estimatedServings) { this.estimatedServings = estimatedServings; return this; }
        public Builder restaurantId(UUID restaurantId) { this.restaurantId = restaurantId; return this; }
        public Builder restaurantName(String restaurantName) { this.restaurantName = restaurantName; return this; }
        public Builder restaurantAddress(String restaurantAddress) { this.restaurantAddress = restaurantAddress; return this; }
        public Builder ngoId(UUID ngoId) { this.ngoId = ngoId; return this; }
        public Builder ngoName(String ngoName) { this.ngoName = ngoName; return this; }
        public Builder orderStatus(String orderStatus) { this.orderStatus = orderStatus; return this; }
        public Builder pickupVerificationQr(String pickupVerificationQr) { this.pickupVerificationQr = pickupVerificationQr; return this; }
        public Builder deliveryVerificationQr(String deliveryVerificationQr) { this.deliveryVerificationQr = deliveryVerificationQr; return this; }
        public Builder estimatedDeliveryTime(ZonedDateTime estimatedDeliveryTime) { this.estimatedDeliveryTime = estimatedDeliveryTime; return this; }
        public Builder actualDeliveryTime(ZonedDateTime actualDeliveryTime) { this.actualDeliveryTime = actualDeliveryTime; return this; }
        public Builder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }

        public OrderDto build() {
            OrderDto dto = new OrderDto();
            dto.setId(id);
            dto.setFoodItemId(foodItemId);
            dto.setFoodTitle(foodTitle);
            dto.setFoodCategory(foodCategory);
            dto.setQuantityKg(quantityKg);
            dto.setEstimatedServings(estimatedServings);
            dto.setRestaurantId(restaurantId);
            dto.setRestaurantName(restaurantName);
            dto.setRestaurantAddress(restaurantAddress);
            dto.setNgoId(ngoId);
            dto.setNgoName(ngoName);
            dto.setOrderStatus(orderStatus);
            dto.setPickupVerificationQr(pickupVerificationQr);
            dto.setDeliveryVerificationQr(deliveryVerificationQr);
            dto.setEstimatedDeliveryTime(estimatedDeliveryTime);
            dto.setActualDeliveryTime(actualDeliveryTime);
            dto.setCreatedAt(createdAt);
            return dto;
        }
    }
}
