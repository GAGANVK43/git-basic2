package com.nourishlink.analytics.entity;

import jakarta.persistence.*;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "impact_metrics")
public class ImpactMetric {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "entity_id")
    private UUID entityId;

    @Column(name = "entity_type", nullable = false)
    private String entityType = "SYSTEM"; // SYSTEM, RESTAURANT, NGO, SPONSOR

    @Column(name = "total_food_rescued_kg", nullable = false)
    private Double totalFoodRescuedKg = 0.0;

    @Column(name = "co2_avoided_kg", nullable = false)
    private Double co2AvoidedKg = 0.0;

    @Column(name = "water_saved_liters", nullable = false)
    private Double waterSavedLiters = 0.0;

    @Column(name = "total_meals_redistributed", nullable = false)
    private Integer totalMealsRedistributed = 0;

    @Column(name = "created_at", nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private ZonedDateTime updatedAt;

    @Version
    private Long version;

    public ImpactMetric() {}

    public ImpactMetric(UUID id, UUID entityId, String entityType, Double totalFoodRescuedKg, Double co2AvoidedKg, Double waterSavedLiters, Integer totalMealsRedistributed, ZonedDateTime createdAt, ZonedDateTime updatedAt, Long version) {
        this.id = id;
        this.entityId = entityId;
        this.entityType = entityType != null ? entityType : "SYSTEM";
        this.totalFoodRescuedKg = totalFoodRescuedKg != null ? totalFoodRescuedKg : 0.0;
        this.co2AvoidedKg = co2AvoidedKg != null ? co2AvoidedKg : 0.0;
        this.waterSavedLiters = waterSavedLiters != null ? waterSavedLiters : 0.0;
        this.totalMealsRedistributed = totalMealsRedistributed != null ? totalMealsRedistributed : 0;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.version = version;
    }

    @PrePersist
    protected void onCreate() {
        ZonedDateTime now = ZonedDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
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
        private UUID entityId;
        private String entityType = "SYSTEM";
        private Double totalFoodRescuedKg = 0.0;
        private Double co2AvoidedKg = 0.0;
        private Double waterSavedLiters = 0.0;
        private Integer totalMealsRedistributed = 0;
        private ZonedDateTime createdAt;
        private ZonedDateTime updatedAt;
        private Long version;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder entityId(UUID entityId) { this.entityId = entityId; return this; }
        public Builder entityType(String entityType) { this.entityType = entityType; return this; }
        public Builder totalFoodRescuedKg(Double totalFoodRescuedKg) { this.totalFoodRescuedKg = totalFoodRescuedKg; return this; }
        public Builder co2AvoidedKg(Double co2AvoidedKg) { this.co2AvoidedKg = co2AvoidedKg; return this; }
        public Builder waterSavedLiters(Double waterSavedLiters) { this.waterSavedLiters = waterSavedLiters; return this; }
        public Builder totalMealsRedistributed(Integer totalMealsRedistributed) { this.totalMealsRedistributed = totalMealsRedistributed; return this; }
        public Builder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(ZonedDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public Builder version(Long version) { this.version = version; return this; }

        public ImpactMetric build() {
            return new ImpactMetric(id, entityId, entityType, totalFoodRescuedKg, co2AvoidedKg, waterSavedLiters, totalMealsRedistributed, createdAt, updatedAt, version);
        }
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getEntityId() { return entityId; }
    public void setEntityId(UUID entityId) { this.entityId = entityId; }
    public String getEntityType() { return entityType; }
    public void setEntityType(String entityType) { this.entityType = entityType; }
    public Double getTotalFoodRescuedKg() { return totalFoodRescuedKg; }
    public void setTotalFoodRescuedKg(Double totalFoodRescuedKg) { this.totalFoodRescuedKg = totalFoodRescuedKg; }
    public Double getCo2AvoidedKg() { return co2AvoidedKg; }
    public void setCo2AvoidedKg(Double co2AvoidedKg) { this.co2AvoidedKg = co2AvoidedKg; }
    public Double getWaterSavedLiters() { return waterSavedLiters; }
    public void setWaterSavedLiters(Double waterSavedLiters) { this.waterSavedLiters = waterSavedLiters; }
    public Integer getTotalMealsRedistributed() { return totalMealsRedistributed; }
    public void setTotalMealsRedistributed(Integer totalMealsRedistributed) { this.totalMealsRedistributed = totalMealsRedistributed; }
    public ZonedDateTime getCreatedAt() { return createdAt; }
    public ZonedDateTime getUpdatedAt() { return updatedAt; }
    public Long getVersion() { return version; }
}
