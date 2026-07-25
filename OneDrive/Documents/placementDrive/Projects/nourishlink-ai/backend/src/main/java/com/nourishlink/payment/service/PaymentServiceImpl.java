package com.nourishlink.payment.service;

import com.nourishlink.common.exception.ResourceNotFoundException;
import com.nourishlink.payment.dto.InitiatePaymentRequest;
import com.nourishlink.payment.dto.PaymentResponseDto;
import com.nourishlink.payment.dto.PaymentWebhookPayload;
import com.nourishlink.payment.entity.Payment;
import com.nourishlink.payment.repository.PaymentRepository;
import com.nourishlink.sponsor.entity.Sponsor;
import com.nourishlink.sponsor.repository.SponsorRepository;
import com.nourishlink.user.entity.User;
import com.nourishlink.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final SponsorRepository sponsorRepository;
    private final UserRepository userRepository;

    public PaymentServiceImpl(
            PaymentRepository paymentRepository,
            SponsorRepository sponsorRepository,
            UserRepository userRepository) {
        this.paymentRepository = paymentRepository;
        this.sponsorRepository = sponsorRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public PaymentResponseDto initiatePayment(String userEmail, InitiatePaymentRequest request) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + userEmail));

        Sponsor sponsor = sponsorRepository.findFirstByUserId(user.getId())
                .orElseGet(() -> sponsorRepository.save(Sponsor.builder()
                        .user(user)
                        .companyName(user.getFullName() + " Individual Sponsor")
                        .build()));

        String txRef = "TXN-NL-" + System.currentTimeMillis();
        String receiptUrl = "https://nourishlink.ai/receipts/" + txRef + ".pdf";

        Payment payment = Payment.builder()
                .sponsor(sponsor)
                .amount(request.getAmount())
                .paymentMethod(request.getPaymentMethod() != null ? request.getPaymentMethod() : "RAZORPAY")
                .paymentStatus("COMPLETED")
                .transactionReference(txRef)
                .receiptUrl(receiptUrl)
                .build();

        Payment saved = paymentRepository.save(payment);

        // Update Sponsor aggregate metrics (₹25 per meal calculation)
        int mealsFunded = request.getAmount().divide(new BigDecimal("25.00"), 0, RoundingMode.FLOOR).intValue();
        sponsor.setTotalFundedAmount(sponsor.getTotalFundedAmount().add(request.getAmount()));
        sponsor.setTotalMealsFunded(sponsor.getTotalMealsFunded() + mealsFunded);
        sponsorRepository.save(sponsor);

        return mapToDto(saved, mealsFunded);
    }

    @Override
    @Transactional
    public PaymentResponseDto processWebhook(PaymentWebhookPayload payload) {
        Payment payment = paymentRepository.findByTransactionReference(payload.getTransactionReference())
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found: " + payload.getTransactionReference()));

        payment.setPaymentStatus(payload.getPaymentStatus().toUpperCase());
        Payment updated = paymentRepository.save(payment);

        int mealsFunded = updated.getAmount().divide(new BigDecimal("25.00"), 0, RoundingMode.FLOOR).intValue();
        return mapToDto(updated, mealsFunded);
    }

    @Override
    public List<PaymentResponseDto> getSponsorPaymentHistory(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + userEmail));

        Sponsor sponsor = sponsorRepository.findFirstByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Sponsor profile not found for user: " + userEmail));

        List<Payment> payments = paymentRepository.findBySponsorId(sponsor.getId());
        return payments.stream().map(p -> {
            int meals = p.getAmount().divide(new BigDecimal("25.00"), 0, RoundingMode.FLOOR).intValue();
            return mapToDto(p, meals);
        }).collect(Collectors.toList());
    }

    @Override
    public PaymentResponseDto getPaymentById(UUID id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment record not found with ID: " + id));
        int meals = payment.getAmount().divide(new BigDecimal("25.00"), 0, RoundingMode.FLOOR).intValue();
        return mapToDto(payment, meals);
    }

    private PaymentResponseDto mapToDto(Payment p, int mealsFunded) {
        String sponsorName = p.getSponsor() != null && p.getSponsor().getCompanyName() != null
                ? p.getSponsor().getCompanyName()
                : "Anonymous Sponsor";

        return PaymentResponseDto.builder()
                .id(p.getId())
                .sponsorId(p.getSponsor() != null ? p.getSponsor().getId() : null)
                .sponsorName(sponsorName)
                .amount(p.getAmount())
                .mealsFunded(mealsFunded)
                .paymentMethod(p.getPaymentMethod())
                .paymentStatus(p.getPaymentStatus())
                .transactionReference(p.getTransactionReference())
                .receiptUrl(p.getReceiptUrl())
                .createdAt(p.getCreatedAt())
                .build();
    }
}
