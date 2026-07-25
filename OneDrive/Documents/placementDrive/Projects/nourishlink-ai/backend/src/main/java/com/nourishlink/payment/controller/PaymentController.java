package com.nourishlink.payment.controller;

import com.nourishlink.common.dto.ApiResponse;
import com.nourishlink.payment.dto.InitiatePaymentRequest;
import com.nourishlink.payment.dto.PaymentResponseDto;
import com.nourishlink.payment.dto.PaymentWebhookPayload;
import com.nourishlink.payment.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/initiate")
    public ResponseEntity<ApiResponse<PaymentResponseDto>> initiatePayment(
            Principal principal,
            @Valid @RequestBody InitiatePaymentRequest request) {
        PaymentResponseDto response = paymentService.initiatePayment(principal.getName(), request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Payment transaction initiated successfully", response));
    }

    @PostMapping("/webhook")
    public ResponseEntity<ApiResponse<PaymentResponseDto>> handleWebhook(
            @RequestBody PaymentWebhookPayload payload) {
        PaymentResponseDto updated = paymentService.processWebhook(payload);
        return ResponseEntity.ok(ApiResponse.success("Webhook processed", updated));
    }

    @GetMapping("/history")
    public ResponseEntity<ApiResponse<List<PaymentResponseDto>>> getPaymentHistory(Principal principal) {
        List<PaymentResponseDto> history = paymentService.getSponsorPaymentHistory(principal.getName());
        return ResponseEntity.ok(ApiResponse.success(history));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PaymentResponseDto>> getPaymentById(@PathVariable UUID id) {
        PaymentResponseDto payment = paymentService.getPaymentById(id);
        return ResponseEntity.ok(ApiResponse.success(payment));
    }
}
