package com.nourishlink.analytics.dto;

public class ImpactSummaryDto {

    private Double totalFoodRescuedKg;
    private Double co2AvoidedKg;
    private Double waterSavedLiters;
    private Integer totalMealsRedistributed;
    private Double equivalentCarsRemoved;

    public ImpactSummaryDto() {}

    public ImpactSummaryDto(Double totalFoodRescuedKg, Double co2AvoidedKg, Double waterSavedLiters, Integer totalMealsRedistributed, Double equivalentCarsRemoved) {
        this.totalFoodRescuedKg = totalFoodRescuedKg;
        this.co2AvoidedKg = co2AvoidedKg;
        this.waterSavedLiters = waterSavedLiters;
        this.totalMealsRedistributed = totalMealsRedistributed;
        this.equivalentCarsRemoved = equivalentCarsRemoved;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Double totalFoodRescuedKg;
        private Double co2AvoidedKg;
        private Double waterSavedLiters;
        private Integer totalMealsRedistributed;
        private Double equivalentCarsRemoved;

        public Builder totalFoodRescuedKg(Double totalFoodRescuedKg) { this.totalFoodRescuedKg = totalFoodRescuedKg; return this; }
        public Builder co2AvoidedKg(Double co2AvoidedKg) { this.co2AvoidedKg = co2AvoidedKg; return this; }
        public Builder waterSavedLiters(Double waterSavedLiters) { this.waterSavedLiters = waterSavedLiters; return this; }
        public Builder totalMealsRedistributed(Integer totalMealsRedistributed) { this.totalMealsRedistributed = totalMealsRedistributed; return this; }
        public Builder equivalentCarsRemoved(Double equivalentCarsRemoved) { this.equivalentCarsRemoved = equivalentCarsRemoved; return this; }

        public ImpactSummaryDto build() {
            return new ImpactSummaryDto(totalFoodRescuedKg, co2AvoidedKg, waterSavedLiters, totalMealsRedistributed, equivalentCarsRemoved);
        }
    }

    public Double getTotalFoodRescuedKg() { return totalFoodRescuedKg; }
    public void setTotalFoodRescuedKg(Double totalFoodRescuedKg) { this.totalFoodRescuedKg = totalFoodRescuedKg; }
    public Double getCo2AvoidedKg() { return co2AvoidedKg; }
    public void setCo2AvoidedKg(Double co2AvoidedKg) { this.co2AvoidedKg = co2AvoidedKg; }
    public Double getWaterSavedLiters() { return waterSavedLiters; }
    public void setWaterSavedLiters(Double waterSavedLiters) { this.waterSavedLiters = waterSavedLiters; }
    public Integer getTotalMealsRedistributed() { return totalMealsRedistributed; }
    public void setTotalMealsRedistributed(Integer totalMealsRedistributed) { this.totalMealsRedistributed = totalMealsRedistributed; }
    public Double getEquivalentCarsRemoved() { return equivalentCarsRemoved; }
    public void setEquivalentCarsRemoved(Double equivalentCarsRemoved) { this.equivalentCarsRemoved = equivalentCarsRemoved; }
}
