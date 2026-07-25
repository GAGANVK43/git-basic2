package com.nourishlink.payment.service;

import com.nourishlink.payment.dto.InitiatePaymentRequest;
import com.nourishlink.payment.dto.PaymentResponseDto;
import com.nourishlink.payment.dto.PaymentWebhookPayload;

import java.util.List;
import java.util.UUID;

public interface PaymentService {
    PaymentResponseDto initiatePayment(String userEmail, InitiatePaymentRequest request);
    PaymentResponseDto processWebhook(PaymentWebhookPayload payload);
    List<PaymentResponseDto> getSponsorPaymentHistory(String userEmail);
    PaymentResponseDto getPaymentById(UUID id);
}
