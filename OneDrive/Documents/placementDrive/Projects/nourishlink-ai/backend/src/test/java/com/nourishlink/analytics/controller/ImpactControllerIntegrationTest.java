package com.nourishlink.analytics.controller;

import com.nourishlink.analytics.entity.ImpactMetric;
import com.nourishlink.analytics.repository.ImpactMetricRepository;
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
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class ImpactControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private SponsorRepository sponsorRepository;

    @Autowired
    private ImpactMetricRepository impactMetricRepository;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    private String sponsorToken;

    @BeforeEach
    void setUp() {
        Role sponsorRole = roleRepository.save(Role.builder().name("ROLE_SPONSOR").description("Sponsor").build());

        User sponsorUser = userRepository.save(User.builder()
                .fullName("Mahindra CSR Trust")
                .email("csr@mahindra.com")
                .phoneNumber("+919876577777")
                .passwordHash("hashedpass")
                .roles(Set.of(sponsorRole))
                .isActive(true)
                .build());

        sponsorRepository.save(Sponsor.builder()
                .user(sponsorUser)
                .companyName("Mahindra Foundation")
                .csrTaxId("CSR-MAH-111")
                .totalFundedAmount(new BigDecimal("15000.00"))
                .totalMealsFunded(600)
                .build());

        sponsorToken = jwtTokenProvider.generateAccessToken(sponsorUser.getEmail(), List.of("ROLE_SPONSOR"));

        impactMetricRepository.save(ImpactMetric.builder()
                .entityType("SYSTEM")
                .totalFoodRescuedKg(3500.0)
                .co2AvoidedKg(8750.0)
                .waterSavedLiters(3500000.0)
                .totalMealsRedistributed(8750)
                .build());
    }

    @Test
    @DisplayName("GET /api/v1/analytics/summary - Success")
    void getSystemImpactSummary_Success() throws Exception {
        mockMvc.perform(get("/api/v1/analytics/summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.totalFoodRescuedKg").value(3500.0));
    }

    @Test
    @DisplayName("GET /api/v1/analytics/esg-report - Success")
    void generateEsgReport_Success() throws Exception {
        mockMvc.perform(get("/api/v1/analytics/esg-report")
                        .header("Authorization", "Bearer " + sponsorToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.organizationName").value("Mahindra Foundation"));
    }
}
