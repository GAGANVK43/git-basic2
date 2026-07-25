package com.nourishlink.payment.dto;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

public class PaymentResponseDto {

    private UUID id;
    private UUID sponsorId;
    private String sponsorName;
    private BigDecimal amount;
    private Integer mealsFunded;
    private String paymentMethod;
    private String paymentStatus;
    private String transactionReference;
    private String receiptUrl;
    private ZonedDateTime createdAt;

    public PaymentResponseDto() {}

    public PaymentResponseDto(UUID id, UUID sponsorId, String sponsorName, BigDecimal amount, Integer mealsFunded, String paymentMethod, String paymentStatus, String transactionReference, String receiptUrl, ZonedDateTime createdAt) {
        this.id = id;
        this.sponsorId = sponsorId;
        this.sponsorName = sponsorName;
        this.amount = amount;
        this.mealsFunded = mealsFunded;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
        this.transactionReference = transactionReference;
        this.receiptUrl = receiptUrl;
        this.createdAt = createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UUID id;
        private UUID sponsorId;
        private String sponsorName;
        private BigDecimal amount;
        private Integer mealsFunded;
        private String paymentMethod;
        private String paymentStatus;
        private String transactionReference;
        private String receiptUrl;
        private ZonedDateTime createdAt;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder sponsorId(UUID sponsorId) { this.sponsorId = sponsorId; return this; }
        public Builder sponsorName(String sponsorName) { this.sponsorName = sponsorName; return this; }
        public Builder amount(BigDecimal amount) { this.amount = amount; return this; }
        public Builder mealsFunded(Integer mealsFunded) { this.mealsFunded = mealsFunded; return this; }
        public Builder paymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; return this; }
        public Builder paymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; return this; }
        public Builder transactionReference(String transactionReference) { this.transactionReference = transactionReference; return this; }
        public Builder receiptUrl(String receiptUrl) { this.receiptUrl = receiptUrl; return this; }
        public Builder createdAt(ZonedDateTime createdAt) { this.createdAt = createdAt; return this; }

        public PaymentResponseDto build() {
            return new PaymentResponseDto(id, sponsorId, sponsorName, amount, mealsFunded, paymentMethod, paymentStatus, transactionReference, receiptUrl, createdAt);
        }
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getSponsorId() { return sponsorId; }
    public void setSponsorId(UUID sponsorId) { this.sponsorId = sponsorId; }
    public String getSponsorName() { return sponsorName; }
    public void setSponsorName(String sponsorName) { this.sponsorName = sponsorName; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public Integer getMealsFunded() { return mealsFunded; }
    public void setMealsFunded(Integer mealsFunded) { this.mealsFunded = mealsFunded; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public String getTransactionReference() { return transactionReference; }
    public void setTransactionReference(String transactionReference) { this.transactionReference = transactionReference; }
    public String getReceiptUrl() { return receiptUrl; }
    public void setReceiptUrl(String receiptUrl) { this.receiptUrl = receiptUrl; }
    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }
}
