package com.nourishlink.payment.service;

import com.nourishlink.payment.dto.InitiatePaymentRequest;
import com.nourishlink.payment.dto.PaymentResponseDto;
import com.nourishlink.payment.entity.Payment;
import com.nourishlink.payment.repository.PaymentRepository;
import com.nourishlink.sponsor.entity.Sponsor;
import com.nourishlink.sponsor.repository.SponsorRepository;
import com.nourishlink.user.entity.User;
import com.nourishlink.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @Mock
    private SponsorRepository sponsorRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private PaymentServiceImpl paymentService;

    private User user;
    private Sponsor sponsor;

    @BeforeEach
    void setUp() {
        user = User.builder()
                .fullName("Reliance CSR Foundation")
                .email("csr@reliance.com")
                .phoneNumber("+919876511111")
                .build();
        user.setId(UUID.randomUUID());

        sponsor = Sponsor.builder()
                .id(UUID.randomUUID())
                .user(user)
                .companyName("Reliance Foundation")
                .totalFundedAmount(BigDecimal.ZERO)
                .totalMealsFunded(0)
                .build();
    }

    @Test
    @DisplayName("initiatePayment - Success & Calculates Meals Funded")
    void initiatePayment_Success() {
        InitiatePaymentRequest req = new InitiatePaymentRequest(new BigDecimal("2500.00"), "RAZORPAY");

        when(userRepository.findByEmail(user.getEmail())).thenReturn(Optional.of(user));
        when(sponsorRepository.findFirstByUserId(user.getId())).thenReturn(Optional.of(sponsor));
        when(paymentRepository.save(any(Payment.class))).thenAnswer(i -> {
            Payment p = i.getArgument(0);
            p.setId(UUID.randomUUID());
            return p;
        });

        PaymentResponseDto dto = paymentService.initiatePayment(user.getEmail(), req);

        assertThat(dto).isNotNull();
        assertThat(dto.getAmount()).isEqualByComparingTo("2500.00");
        assertThat(dto.getMealsFunded()).isEqualTo(100); // 2500 / 25 = 100 meals
        verify(sponsorRepository, times(1)).save(sponsor);
    }
}
