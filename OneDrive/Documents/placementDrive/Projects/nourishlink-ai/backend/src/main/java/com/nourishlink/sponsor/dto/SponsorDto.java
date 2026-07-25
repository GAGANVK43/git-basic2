package com.nourishlink.sponsor.dto;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

public class SponsorDto {

    private UUID id;
    private UUID userId;
    private String fullName;
    private String email;
    private String companyName;
    private String csrTaxId;
    private BigDecimal totalFundedAmount;
    private Integer totalMealsFunded;
    private ZonedDateTime createdAt;

    public SponsorDto() {}

    public SponsorDto(UUID id, UUID userId, String fullName, String email, String companyName, String csrTaxId, BigDecimal totalFundedAmount, Integer totalMealsFunded, ZonedDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.companyName = companyName;
        this.csrTaxId = csrTaxId;
        this.totalFundedAmount = totalFundedAmount;
        this.totalMealsFunded = totalMealsFunded;
        this.createdAt = createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private UUID userId;
        private String fullName;
        private String email;
        private String companyName;
        private String csrTaxId;
        private BigDecimal totalFundedAmount;
        private Integer totalMealsFunded;
        private ZonedDateTime createdAt;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder userId(UUID userId) { this.userId = userId; return this; }
        public Builder fullName(String fullName) { this.fullName = fullName; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder companyName(String companyName) { this.companyName = companyName; return this; }
        public Builder csrTaxId(String csrTaxId) { this.csrTaxId = csrTaxId; return this; }
        public Builder totalFundedAmount(BigDecimal totalFundedAmount) { this.totalFundedAmount = totalFundedAmount; return this; }
        public Builder totalMealsFunded(Integer totalMealsFunded) { this.totalMealsFunded = totalMealsFunded; return this; }
        public Builder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }

        public SponsorDto build() {
            return new SponsorDto(id, userId, fullName, email, companyName, csrTaxId, totalFundedAmount, totalMealsFunded, createdAt);
        }
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getCsrTaxId() { return csrTaxId; }
    public void setCsrTaxId(String csrTaxId) { this.csrTaxId = csrTaxId; }
    public BigDecimal getTotalFundedAmount() { return totalFundedAmount; }
    public void setTotalFundedAmount(BigDecimal totalFundedAmount) { this.totalFundedAmount = totalFundedAmount; }
    public Integer getTotalMealsFunded() { return totalMealsFunded; }
    public void setTotalMealsFunded(Integer totalMealsFunded) { this.totalMealsFunded = totalMealsFunded; }
    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }
}
