package com.nourishlink.analytics.service;

import com.nourishlink.analytics.dto.EsgReportDto;
import com.nourishlink.analytics.dto.ImpactSummaryDto;
import com.nourishlink.analytics.entity.ImpactMetric;
import com.nourishlink.analytics.repository.ImpactMetricRepository;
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
class ImpactServiceTest {

    @Mock
    private ImpactMetricRepository impactMetricRepository;

    @Mock
    private SponsorRepository sponsorRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ImpactServiceImpl impactService;

    private User sponsorUser;
    private Sponsor sponsor;
    private ImpactMetric systemMetric;

    @BeforeEach
    void setUp() {
        sponsorUser = User.builder()
                .fullName("Wipro Environmental Fund")
                .email("esg@wipro.com")
                .phoneNumber("+919876588888")
                .build();
        sponsorUser.setId(UUID.randomUUID());

        sponsor = Sponsor.builder()
                .id(UUID.randomUUID())
                .user(sponsorUser)
                .companyName("Wipro Foundation")
                .csrTaxId("CSR-WIPRO-555")
                .totalFundedAmount(new BigDecimal("10000.00"))
                .totalMealsFunded(400)
                .build();

        systemMetric = ImpactMetric.builder()
                .id(UUID.randomUUID())
                .entityType("SYSTEM")
                .totalFoodRescuedKg(2000.0)
                .co2AvoidedKg(5000.0)
                .waterSavedLiters(2000000.0)
                .totalMealsRedistributed(5000)
                .build();
    }

    @Test
    @DisplayName("getSystemImpactSummary - Returns Aggregated Carbon & Water Savings")
    void getSystemImpactSummary_Success() {
        when(impactMetricRepository.findFirstByEntityType("SYSTEM")).thenReturn(Optional.of(systemMetric));

        ImpactSummaryDto summary = impactService.getSystemImpactSummary();

        assertThat(summary).isNotNull();
        assertThat(summary.getTotalFoodRescuedKg()).isEqualTo(2000.0);
        assertThat(summary.getCo2AvoidedKg()).isEqualTo(5000.0);
        assertThat(summary.getEquivalentCarsRemoved()).isGreaterThan(1.0);
    }

    @Test
    @DisplayName("generateEsgReport - Calculates Audited Corporate Scope 3 Metrics")
    void generateEsgReport_Success() {
        when(userRepository.findByEmail(sponsorUser.getEmail())).thenReturn(Optional.of(sponsorUser));
        when(sponsorRepository.findFirstByUserId(sponsorUser.getId())).thenReturn(Optional.of(sponsor));

        EsgReportDto report = impactService.generateEsgReport(sponsorUser.getEmail());

        assertThat(report).isNotNull();
        assertThat(report.getOrganizationName()).isEqualTo("Wipro Foundation");
        assertThat(report.getMealsSponsored()).isEqualTo(400);
        assertThat(report.getAuditCertificateUrl()).contains("ESG-CERT-");
    }
}
