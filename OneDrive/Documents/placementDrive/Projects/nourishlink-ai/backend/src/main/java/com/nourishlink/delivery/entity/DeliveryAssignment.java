package com.nourishlink.delivery.entity;

import com.nourishlink.order.entity.Order;
import jakarta.persistence.*;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "delivery_assignments")
public class DeliveryAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "delivery_partner_id", nullable = false)
    private DeliveryPartner deliveryPartner;

    @Column(name = "status", nullable = false)
    private String status = "ASSIGNED";

    @Column(name = "assigned_at", nullable = false)
    private ZonedDateTime assignedAt;

    @Column(name = "picked_up_at")
    private ZonedDateTime pickedUpAt;

    @Column(name = "delivered_at")
    private ZonedDateTime deliveredAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private ZonedDateTime updatedAt;

    @Version
    private Long version;

    public DeliveryAssignment() {}

    public DeliveryAssignment(UUID id, Order order, DeliveryPartner deliveryPartner, String status, ZonedDateTime assignedAt, ZonedDateTime pickedUpAt, ZonedDateTime deliveredAt, ZonedDateTime createdAt, ZonedDateTime updatedAt, Long version) {
        this.id = id;
        this.order = order;
        this.deliveryPartner = deliveryPartner;
        this.status = status != null ? status : "ASSIGNED";
        this.assignedAt = assignedAt != null ? assignedAt : ZonedDateTime.now();
        this.pickedUpAt = pickedUpAt;
        this.deliveredAt = deliveredAt;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.version = version;
    }

    @PrePersist
    protected void onCreate() {
        ZonedDateTime now = ZonedDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
        if (this.assignedAt == null) {
            this.assignedAt = now;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = ZonedDateTime.now();
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private Order order;
        private DeliveryPartner deliveryPartner;
        private String status = "ASSIGNED";
        private ZonedDateTime assignedAt;
        private ZonedDateTime pickedUpAt;
        private ZonedDateTime deliveredAt;
        private ZonedDateTime createdAt;
        private ZonedDateTime updatedAt;
        private Long version;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder order(Order order) { this.order = order; return this; }
        public Builder deliveryPartner(DeliveryPartner deliveryPartner) { this.deliveryPartner = deliveryPartner; return this; }
        public Builder status(String status) { this.status = status; return this; }
        public Builder assignedAt(ZonedDateTime assignedAt) { this.assignedAt = assignedAt; return this; }
        public Builder pickedUpAt(ZonedDateTime pickedUpAt) { this.pickedUpAt = pickedUpAt; return this; }
        public Builder deliveredAt(ZonedDateTime deliveredAt) { this.deliveredAt = deliveredAt; return this; }
        public Builder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(ZonedDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public Builder version(Long version) { this.version = version; return this; }

        public DeliveryAssignment build() {
            return new DeliveryAssignment(id, order, deliveryPartner, status, assignedAt, pickedUpAt, deliveredAt, createdAt, updatedAt, version);
        }
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
    public DeliveryPartner getDeliveryPartner() { return deliveryPartner; }
    public void setDeliveryPartner(DeliveryPartner deliveryPartner) { this.deliveryPartner = deliveryPartner; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public ZonedDateTime getAssignedAt() { return assignedAt; }
    public void setAssignedAt(ZonedDateTime assignedAt) { this.assignedAt = assignedAt; }
    public ZonedDateTime getPickedUpAt() { return pickedUpAt; }
    public void setPickedUpAt(ZonedDateTime pickedUpAt) { this.pickedUpAt = pickedUpAt; }
    public ZonedDateTime getDeliveredAt() { return deliveredAt; }
    public void setDeliveredAt(ZonedDateTime deliveredAt) { this.deliveredAt = deliveredAt; }
    public ZonedDateTime getCreatedAt() { return createdAt; }
    public ZonedDateTime getUpdatedAt() { return updatedAt; }
    public Long getVersion() { return version; }
}
