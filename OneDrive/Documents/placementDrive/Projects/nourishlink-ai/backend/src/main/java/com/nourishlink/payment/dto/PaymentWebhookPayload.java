package com.nourishlink.payment.dto;

import java.math.BigDecimal;

public class PaymentWebhookPayload {

    private String transactionReference;
    private String paymentStatus;
    private BigDecimal amount;
    private String gatewaySignature;

    public PaymentWebhookPayload() {}

    public PaymentWebhookPayload(String transactionReference, String paymentStatus, BigDecimal amount, String gatewaySignature) {
        this.transactionReference = transactionReference;
        this.paymentStatus = paymentStatus;
        this.amount = amount;
        this.gatewaySignature = gatewaySignature;
    }

    public String getTransactionReference() { return transactionReference; }
    public void setTransactionReference(String transactionReference) { this.transactionReference = transactionReference; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getGatewaySignature() { return gatewaySignature; }
    public void setGatewaySignature(String gatewaySignature) { this.gatewaySignature = gatewaySignature; }
}
