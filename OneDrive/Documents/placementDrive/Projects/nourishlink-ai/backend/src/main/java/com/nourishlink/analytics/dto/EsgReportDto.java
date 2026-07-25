package com.nourishlink.analytics.dto;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

public class EsgReportDto {

    private UUID reportId;
    private String organizationName;
    private String csrTaxId;
    private BigDecimal totalFundingProvided;
    private Double foodWasteDivertedKg;
    private Double Scope3EmissionsAvoidedCo2eKg;
    private Double waterConservedLiters;
    private Integer mealsSponsored;
    private String auditCertificateUrl;
    private ZonedDateTime generatedAt;

    public EsgReportDto() {}

    public EsgReportDto(UUID reportId, String organizationName, String csrTaxId, BigDecimal totalFundingProvided, Double foodWasteDivertedKg, Double scope3EmissionsAvoidedCo2eKg, Double waterConservedLiters, Integer mealsSponsored, String auditCertificateUrl, ZonedDateTime generatedAt) {
        this.reportId = reportId;
        this.organizationName = organizationName;
        this.csrTaxId = csrTaxId;
        this.totalFundingProvided = totalFundingProvided;
        this.foodWasteDivertedKg = foodWasteDivertedKg;
        this.Scope3EmissionsAvoidedCo2eKg = scope3EmissionsAvoidedCo2eKg;
        this.waterConservedLiters = waterConservedLiters;
        this.mealsSponsored = mealsSponsored;
        this.auditCertificateUrl = auditCertificateUrl;
        this.generatedAt = generatedAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID reportId;
        private String organizationName;
        private String csrTaxId;
        private BigDecimal totalFundingProvided;
        private Double foodWasteDivertedKg;
        private Double Scope3EmissionsAvoidedCo2eKg;
        private Double waterConservedLiters;
        private Integer mealsSponsored;
        private String auditCertificateUrl;
        private ZonedDateTime generatedAt;

        public Builder reportId(UUID reportId) { this.reportId = reportId; return this; }
        public Builder organizationName(String organizationName) { this.organizationName = organizationName; return this; }
        public Builder csrTaxId(String csrTaxId) { this.csrTaxId = csrTaxId; return this; }
        public Builder totalFundingProvided(BigDecimal totalFundingProvided) { this.totalFundingProvided = totalFundingProvided; return this; }
        public Builder foodWasteDivertedKg(Double foodWasteDivertedKg) { this.foodWasteDivertedKg = foodWasteDivertedKg; return this; }
        public Builder Scope3EmissionsAvoidedCo2eKg(Double Scope3EmissionsAvoidedCo2eKg) { this.Scope3EmissionsAvoidedCo2eKg = Scope3EmissionsAvoidedCo2eKg; return this; }
        public Builder waterConservedLiters(Double waterConservedLiters) { this.waterConservedLiters = waterConservedLiters; return this; }
        public Builder mealsSponsored(Integer mealsSponsored) { this.mealsSponsored = mealsSponsored; return this; }
        public Builder auditCertificateUrl(String auditCertificateUrl) { this.auditCertificateUrl = auditCertificateUrl; return this; }
        public Builder generatedAt(ZonedDateTime generatedAt) { this.generatedAt = generatedAt; return this; }

        public EsgReportDto build() {
            return new EsgReportDto(reportId, organizationName, csrTaxId, totalFundingProvided, foodWasteDivertedKg, Scope3EmissionsAvoidedCo2eKg, waterConservedLiters, mealsSponsored, auditCertificateUrl, generatedAt);
        }
    }

    public UUID getReportId() { return reportId; }
    public void setReportId(UUID reportId) { this.reportId = reportId; }
    public String getOrganizationName() { return organizationName; }
    public void setOrganizationName(String organizationName) { this.organizationName = organizationName; }
    public String getCsrTaxId() { return csrTaxId; }
    public void setCsrTaxId(String csrTaxId) { this.csrTaxId = csrTaxId; }
    public BigDecimal getTotalFundingProvided() { return totalFundingProvided; }
    public void setTotalFundingProvided(BigDecimal totalFundingProvided) { this.totalFundingProvided = totalFundingProvided; }
    public Double getFoodWasteDivertedKg() { return foodWasteDivertedKg; }
    public void setFoodWasteDivertedKg(Double foodWasteDivertedKg) { this.foodWasteDivertedKg = foodWasteDivertedKg; }
    public Double getScope3EmissionsAvoidedCo2eKg() { return Scope3EmissionsAvoidedCo2eKg; }
    public void setScope3EmissionsAvoidedCo2eKg(Double scope3EmissionsAvoidedCo2eKg) { Scope3EmissionsAvoidedCo2eKg = scope3EmissionsAvoidedCo2eKg; }
    public Double getWaterConservedLiters() { return waterConservedLiters; }
    public void setWaterConservedLiters(Double waterConservedLiters) { this.waterConservedLiters = waterConservedLiters; }
    public Integer getMealsSponsored() { return mealsSponsored; }
    public void setMealsSponsored(Integer mealsSponsored) { this.mealsSponsored = mealsSponsored; }
    public String getAuditCertificateUrl() { return auditCertificateUrl; }
    public void setAuditCertificateUrl(String auditCertificateUrl) { this.auditCertificateUrl = auditCertificateUrl; }
    public ZonedDateTime getGeneratedAt() { return generatedAt; }
    public void setGeneratedAt(ZonedDateTime generatedAt) { this.generatedAt = generatedAt; }
}
