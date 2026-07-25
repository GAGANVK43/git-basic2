package com.nourishlink.payment.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nourishlink.payment.dto.InitiatePaymentRequest;
import com.nourishlink.security.JwtTokenProvider;
import com.nourishlink.sponsor.entity.Sponsor;
import com.nourishlink.sponsor.repository.SponsorRepository;
import com.nourishlink.user.entity.Role;
import com.nourishlink.user.entity.User;
import com.nourishlink.user.repository.RoleRepository;
import com.nourishlink.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class PaymentControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private SponsorRepository sponsorRepository;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private ObjectMapper objectMapper;

    private String sponsorToken;

    @BeforeEach
    void setUp() {
        Role sponsorRole = roleRepository.save(Role.builder().name("ROLE_SPONSOR").description("Sponsor").build());

        User sponsorUser = userRepository.save(User.builder()
                .fullName("Infosys CSR")
                .email("csr@infosys.com")
                .phoneNumber("+919876544444")
                .passwordHash("hashedpass")
                .roles(Set.of(sponsorRole))
                .isActive(true)
                .build());

        sponsorRepository.save(Sponsor.builder()
                .user(sponsorUser)
                .companyName("Infosys Foundation")
                .csrTaxId("CSR-INFO-777")
                .build());

        sponsorToken = jwtTokenProvider.generateAccessToken(sponsorUser.getEmail(), List.of("ROLE_SPONSOR"));
    }

    @Test
    @DisplayName("POST /api/v1/payments/initiate - Success")
    void initiatePayment_Success() throws Exception {
        InitiatePaymentRequest req = new InitiatePaymentRequest(new BigDecimal("1000.00"), "RAZORPAY");

        mockMvc.perform(post("/api/v1/payments/initiate")
                        .header("Authorization", "Bearer " + sponsorToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.amount").value(1000.00))
                .andExpect(jsonPath("$.data.mealsFunded").value(40));
    }

    @Test
    @DisplayName("GET /api/v1/sponsors/leaderboard - Success")
    void getLeaderboard_Success() throws Exception {
        mockMvc.perform(get("/api/v1/sponsors/leaderboard"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }
}
