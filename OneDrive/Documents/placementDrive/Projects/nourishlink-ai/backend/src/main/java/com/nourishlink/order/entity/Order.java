package com.nourishlink.order.entity;

import com.nourishlink.common.entity.BaseEntity;
import com.nourishlink.delivery.entity.DeliveryPartner;
import com.nourishlink.food.entity.FoodItem;
import com.nourishlink.ngo.entity.Ngo;
import com.nourishlink.restaurant.entity.Restaurant;
import com.nourishlink.sponsor.entity.Sponsor;
import jakarta.persistence.*;

import java.time.ZonedDateTime;

@Entity
@Table(name = "orders")
public class Order extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "food_item_id", nullable = false)
    private FoodItem foodItem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ngo_id", nullable = false)
    private Ngo ngo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sponsor_id")
    private Sponsor sponsor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "delivery_partner_id")
    private DeliveryPartner deliveryPartner;

    @Column(name = "order_status", nullable = false, length = 50)
    private String orderStatus = "CREATED";

    @Column(name = "pickup_verification_qr", length = 100)
    private String pickupVerificationQr;

    @Column(name = "delivery_verification_qr", length = 100)
    private String deliveryVerificationQr;

    @Column(name = "pickup_photo_url", length = 500)
    private String pickupPhotoUrl;

    @Column(name = "delivery_photo_url", length = 500)
    private String deliveryPhotoUrl;

    @Column(name = "estimated_delivery_time")
    private ZonedDateTime estimatedDeliveryTime;

    @Column(name = "actual_delivery_time")
    private ZonedDateTime actualDeliveryTime;

    public Order() {}

    public Order(FoodItem foodItem, Restaurant restaurant, Ngo ngo, Sponsor sponsor, DeliveryPartner deliveryPartner,
                 String orderStatus, String pickupVerificationQr, String deliveryVerificationQr, String pickupPhotoUrl,
                 String deliveryPhotoUrl, ZonedDateTime estimatedDeliveryTime, ZonedDateTime actualDeliveryTime) {
        this.foodItem = foodItem;
        this.restaurant = restaurant;
        this.ngo = ngo;
        this.sponsor = sponsor;
        this.deliveryPartner = deliveryPartner;
        if (orderStatus != null) this.orderStatus = orderStatus;
        this.pickupVerificationQr = pickupVerificationQr;
        this.deliveryVerificationQr = deliveryVerificationQr;
        this.pickupPhotoUrl = pickupPhotoUrl;
        this.deliveryPhotoUrl = deliveryPhotoUrl;
        this.estimatedDeliveryTime = estimatedDeliveryTime;
        this.actualDeliveryTime = actualDeliveryTime;
    }

    public FoodItem getFoodItem() { return foodItem; }
    public void setFoodItem(FoodItem foodItem) { this.foodItem = foodItem; }

    public Restaurant getRestaurant() { return restaurant; }
    public void setRestaurant(Restaurant restaurant) { this.restaurant = restaurant; }

    public Ngo getNgo() { return ngo; }
    public void setNgo(Ngo ngo) { this.ngo = ngo; }

    public Sponsor getSponsor() { return sponsor; }
    public void setSponsor(Sponsor sponsor) { this.sponsor = sponsor; }

    public DeliveryPartner getDeliveryPartner() { return deliveryPartner; }
    public void setDeliveryPartner(DeliveryPartner deliveryPartner) { this.deliveryPartner = deliveryPartner; }

    public String getOrderStatus() { return orderStatus; }
    public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }

    public String getPickupVerificationQr() { return pickupVerificationQr; }
    public void setPickupVerificationQr(String pickupVerificationQr) { this.pickupVerificationQr = pickupVerificationQr; }

    public String getDeliveryVerificationQr() { return deliveryVerificationQr; }
    public void setDeliveryVerificationQr(String deliveryVerificationQr) { this.deliveryVerificationQr = deliveryVerificationQr; }

    public String getPickupPhotoUrl() { return pickupPhotoUrl; }
    public void setPickupPhotoUrl(String pickupPhotoUrl) { this.pickupPhotoUrl = pickupPhotoUrl; }

    public String getDeliveryPhotoUrl() { return deliveryPhotoUrl; }
    public void setDeliveryPhotoUrl(String deliveryPhotoUrl) { this.deliveryPhotoUrl = deliveryPhotoUrl; }

    public ZonedDateTime getEstimatedDeliveryTime() { return estimatedDeliveryTime; }
    public void setEstimatedDeliveryTime(ZonedDateTime estimatedDeliveryTime) { this.estimatedDeliveryTime = estimatedDeliveryTime; }

    public ZonedDateTime getActualDeliveryTime() { return actualDeliveryTime; }
    public void setActualDeliveryTime(ZonedDateTime actualDeliveryTime) { this.actualDeliveryTime = actualDeliveryTime; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private FoodItem foodItem;
        private Restaurant restaurant;
        private Ngo ngo;
        private Sponsor sponsor;
        private DeliveryPartner deliveryPartner;
        private String orderStatus = "CREATED";
        private String pickupVerificationQr;
        private String deliveryVerificationQr;
        private String pickupPhotoUrl;
        private String deliveryPhotoUrl;
        private ZonedDateTime estimatedDeliveryTime;
        private ZonedDateTime actualDeliveryTime;

        public Builder foodItem(FoodItem foodItem) { this.foodItem = foodItem; return this; }
        public Builder restaurant(Restaurant restaurant) { this.restaurant = restaurant; return this; }
        public Builder ngo(Ngo ngo) { this.ngo = ngo; return this; }
        public Builder sponsor(Sponsor sponsor) { this.sponsor = sponsor; return this; }
        public Builder deliveryPartner(DeliveryPartner deliveryPartner) { this.deliveryPartner = deliveryPartner; return this; }
        public Builder orderStatus(String orderStatus) { this.orderStatus = orderStatus; return this; }
        public Builder pickupVerificationQr(String pickupVerificationQr) { this.pickupVerificationQr = pickupVerificationQr; return this; }
        public Builder deliveryVerificationQr(String deliveryVerificationQr) { this.deliveryVerificationQr = deliveryVerificationQr; return this; }
        public Builder pickupPhotoUrl(String pickupPhotoUrl) { this.pickupPhotoUrl = pickupPhotoUrl; return this; }
        public Builder deliveryPhotoUrl(String deliveryPhotoUrl) { this.deliveryPhotoUrl = deliveryPhotoUrl; return this; }
        public Builder estimatedDeliveryTime(ZonedDateTime estimatedDeliveryTime) { this.estimatedDeliveryTime = estimatedDeliveryTime; return this; }
        public Builder actualDeliveryTime(ZonedDateTime actualDeliveryTime) { this.actualDeliveryTime = actualDeliveryTime; return this; }

        public Order build() {
            return new Order(foodItem, restaurant, ngo, sponsor, deliveryPartner, orderStatus, pickupVerificationQr, deliveryVerificationQr, pickupPhotoUrl, deliveryPhotoUrl, estimatedDeliveryTime, actualDeliveryTime);
        }
    }
}
