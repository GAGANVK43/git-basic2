package com.nourishlink.ai.dto;

import java.math.BigDecimal;

public class DynamicPricingResponseDto {

    private BigDecimal originalBasePrice;
    private BigDecimal calculatedDynamicPrice;
    private Double discountPercentage;
    private Double hoursRemaining;
    private String priceStrategyRecommendation;

    public DynamicPricingResponseDto() {}

    public DynamicPricingResponseDto(BigDecimal originalBasePrice, BigDecimal calculatedDynamicPrice, Double discountPercentage, Double hoursRemaining, String priceStrategyRecommendation) {
        this.originalBasePrice = originalBasePrice;
        this.calculatedDynamicPrice = calculatedDynamicPrice;
        this.discountPercentage = discountPercentage;
        this.hoursRemaining = hoursRemaining;
        this.priceStrategyRecommendation = priceStrategyRecommendation;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private BigDecimal originalBasePrice;
        private BigDecimal calculatedDynamicPrice;
        private Double discountPercentage;
        private Double hoursRemaining;
        private String priceStrategyRecommendation;

        public Builder originalBasePrice(BigDecimal originalBasePrice) { this.originalBasePrice = originalBasePrice; return this; }
        public Builder calculatedDynamicPrice(BigDecimal calculatedDynamicPrice) { this.calculatedDynamicPrice = calculatedDynamicPrice; return this; }
        public Builder discountPercentage(Double discountPercentage) { this.discountPercentage = discountPercentage; return this; }
        public Builder hoursRemaining(Double hoursRemaining) { this.hoursRemaining = hoursRemaining; return this; }
        public Builder priceStrategyRecommendation(String priceStrategyRecommendation) { this.priceStrategyRecommendation = priceStrategyRecommendation; return this; }

        public DynamicPricingResponseDto build() {
            return new DynamicPricingResponseDto(originalBasePrice, calculatedDynamicPrice, discountPercentage, hoursRemaining, priceStrategyRecommendation);
        }
    }

    public BigDecimal getOriginalBasePrice() { return originalBasePrice; }
    public void setOriginalBasePrice(BigDecimal originalBasePrice) { this.originalBasePrice = originalBasePrice; }
    public BigDecimal getCalculatedDynamicPrice() { return calculatedDynamicPrice; }
    public void setCalculatedDynamicPrice(BigDecimal calculatedDynamicPrice) { this.calculatedDynamicPrice = calculatedDynamicPrice; }
    public Double getDiscountPercentage() { return discountPercentage; }
    public void setDiscountPercentage(Double discountPercentage) { this.discountPercentage = discountPercentage; }
    public Double getHoursRemaining() { return hoursRemaining; }
    public void setHoursRemaining(Double hoursRemaining) { this.hoursRemaining = hoursRemaining; }
    public String getPriceStrategyRecommendation() { return priceStrategyRecommendation; }
    public void setPriceStrategyRecommendation(String priceStrategyRecommendation) { this.priceStrategyRecommendation = priceStrategyRecommendation; }
}
