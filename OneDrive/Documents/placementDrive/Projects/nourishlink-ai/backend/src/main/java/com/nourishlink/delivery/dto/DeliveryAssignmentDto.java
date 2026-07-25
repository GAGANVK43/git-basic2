package com.nourishlink.delivery.dto;

import java.time.ZonedDateTime;
import java.util.UUID;

public class DeliveryAssignmentDto {

    private UUID id;
    private UUID orderId;
    private UUID foodItemId;
    private String foodTitle;
    private String restaurantName;
    private String restaurantAddress;
    private String ngoName;
    private String ngoAddress;
    private UUID deliveryPartnerId;
    private String deliveryPartnerName;
    private String status;
    private String pickupVerificationQr;
    private String deliveryVerificationQr;
    private ZonedDateTime assignedAt;
    private ZonedDateTime pickedUpAt;
    private ZonedDateTime deliveredAt;

    public DeliveryAssignmentDto() {}

    public DeliveryAssignmentDto(UUID id, UUID orderId, UUID foodItemId, String foodTitle, String restaurantName, String restaurantAddress, String ngoName, String ngoAddress, UUID deliveryPartnerId, String deliveryPartnerName, String status, String pickupVerificationQr, String deliveryVerificationQr, ZonedDateTime assignedAt, ZonedDateTime pickedUpAt, ZonedDateTime deliveredAt) {
        this.id = id;
        this.orderId = orderId;
        this.foodItemId = foodItemId;
        this.foodTitle = foodTitle;
        this.restaurantName = restaurantName;
        this.restaurantAddress = restaurantAddress;
        this.ngoName = ngoName;
        this.ngoAddress = ngoAddress;
        this.deliveryPartnerId = deliveryPartnerId;
        this.deliveryPartnerName = deliveryPartnerName;
        this.status = status;
        this.pickupVerificationQr = pickupVerificationQr;
        this.deliveryVerificationQr = deliveryVerificationQr;
        this.assignedAt = assignedAt;
        this.pickedUpAt = pickedUpAt;
        this.deliveredAt = deliveredAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private UUID orderId;
        private UUID foodItemId;
        private String foodTitle;
        private String restaurantName;
        private String restaurantAddress;
        private String ngoName;
        private String ngoAddress;
        private UUID deliveryPartnerId;
        private String deliveryPartnerName;
        private String status;
        private String pickupVerificationQr;
        private String deliveryVerificationQr;
        private ZonedDateTime assignedAt;
        private ZonedDateTime pickedUpAt;
        private ZonedDateTime deliveredAt;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder orderId(UUID orderId) { this.orderId = orderId; return this; }
        public Builder foodItemId(UUID foodItemId) { this.foodItemId = foodItemId; return this; }
        public Builder foodTitle(String foodTitle) { this.foodTitle = foodTitle; return this; }
        public Builder restaurantName(String restaurantName) { this.restaurantName = restaurantName; return this; }
        public Builder restaurantAddress(String restaurantAddress) { this.restaurantAddress = restaurantAddress; return this; }
        public Builder ngoName(String ngoName) { this.ngoName = ngoName; return this; }
        public Builder ngoAddress(String ngoAddress) { this.ngoAddress = ngoAddress; return this; }
        public Builder deliveryPartnerId(UUID deliveryPartnerId) { this.deliveryPartnerId = deliveryPartnerId; return this; }
        public Builder deliveryPartnerName(String deliveryPartnerName) { this.deliveryPartnerName = deliveryPartnerName; return this; }
        public Builder status(String status) { this.status = status; return this; }
        public Builder pickupVerificationQr(String pickupVerificationQr) { this.pickupVerificationQr = pickupVerificationQr; return this; }
        public Builder deliveryVerificationQr(String deliveryVerificationQr) { this.deliveryVerificationQr = deliveryVerificationQr; return this; }
        public Builder assignedAt(ZonedDateTime assignedAt) { this.assignedAt = assignedAt; return this; }
        public Builder pickedUpAt(ZonedDateTime pickedUpAt) { this.pickedUpAt = pickedUpAt; return this; }
        public Builder deliveredAt(ZonedDateTime deliveredAt) { this.deliveredAt = deliveredAt; return this; }

        public DeliveryAssignmentDto build() {
            return new DeliveryAssignmentDto(id, orderId, foodItemId, foodTitle, restaurantName, restaurantAddress, ngoName, ngoAddress, deliveryPartnerId, deliveryPartnerName, status, pickupVerificationQr, deliveryVerificationQr, assignedAt, pickedUpAt, deliveredAt);
        }
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getOrderId() { return orderId; }
    public void setOrderId(UUID orderId) { this.orderId = orderId; }
    public UUID getFoodItemId() { return foodItemId; }
    public void setFoodItemId(UUID foodItemId) { this.foodItemId = foodItemId; }
    public String getFoodTitle() { return foodTitle; }
    public void setFoodTitle(String foodTitle) { this.foodTitle = foodTitle; }
    public String getRestaurantName() { return restaurantName; }
    public void setRestaurantName(String restaurantName) { this.restaurantName = restaurantName; }
    public String getRestaurantAddress() { return restaurantAddress; }
    public void setRestaurantAddress(String restaurantAddress) { this.restaurantAddress = restaurantAddress; }
    public String getNgoName() { return ngoName; }
    public void setNgoName(String ngoName) { this.ngoName = ngoName; }
    public String getNgoAddress() { return ngoAddress; }
    public void setNgoAddress(String ngoAddress) { this.ngoAddress = ngoAddress; }
    public UUID getDeliveryPartnerId() { return deliveryPartnerId; }
    public void setDeliveryPartnerId(UUID deliveryPartnerId) { this.deliveryPartnerId = deliveryPartnerId; }
    public String getDeliveryPartnerName() { return deliveryPartnerName; }
    public void setDeliveryPartnerName(String deliveryPartnerName) { this.deliveryPartnerName = deliveryPartnerName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getPickupVerificationQr() { return pickupVerificationQr; }
    public void setPickupVerificationQr(String pickupVerificationQr) { this.pickupVerificationQr = pickupVerificationQr; }
    public String getDeliveryVerificationQr() { return deliveryVerificationQr; }
    public void setDeliveryVerificationQr(String deliveryVerificationQr) { this.deliveryVerificationQr = deliveryVerificationQr; }
    public ZonedDateTime getAssignedAt() { return assignedAt; }
    public void setAssignedAt(ZonedDateTime assignedAt) { this.assignedAt = assignedAt; }
    public ZonedDateTime getPickedUpAt() { return pickedUpAt; }
    public void setPickedUpAt(ZonedDateTime pickedUpAt) { this.pickedUpAt = pickedUpAt; }
    public ZonedDateTime getDeliveredAt() { return deliveredAt; }
    public void setDeliveredAt(ZonedDateTime deliveredAt) { this.deliveredAt = deliveredAt; }
}
