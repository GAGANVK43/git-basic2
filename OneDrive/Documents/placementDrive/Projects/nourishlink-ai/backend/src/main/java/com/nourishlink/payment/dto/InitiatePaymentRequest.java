package com.nourishlink.payment.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class InitiatePaymentRequest {

    @NotNull(message = "Payment amount is required")
    @DecimalMin(value = "10.00", message = "Minimum sponsorship donation is ₹10.00")
    private BigDecimal amount;

    private String paymentMethod = "RAZORPAY";

    public InitiatePaymentRequest() {}

    public InitiatePaymentRequest(BigDecimal amount, String paymentMethod) {
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
}
