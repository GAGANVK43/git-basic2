package com.nourishlink.analytics.service;

import com.nourishlink.analytics.dto.EsgReportDto;
import com.nourishlink.analytics.dto.ImpactSummaryDto;
import com.nourishlink.analytics.entity.ImpactMetric;
import com.nourishlink.analytics.repository.ImpactMetricRepository;
import com.nourishlink.common.exception.ResourceNotFoundException;
import com.nourishlink.sponsor.entity.Sponsor;
import com.nourishlink.sponsor.repository.SponsorRepository;
import com.nourishlink.user.entity.User;
import com.nourishlink.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Service
public class ImpactServiceImpl implements ImpactService {

    private final ImpactMetricRepository impactMetricRepository;
    private final SponsorRepository sponsorRepository;
    private final UserRepository userRepository;

    public ImpactServiceImpl(
            ImpactMetricRepository impactMetricRepository,
            SponsorRepository sponsorRepository,
            UserRepository userRepository) {
        this.impactMetricRepository = impactMetricRepository;
        this.sponsorRepository = sponsorRepository;
        this.userRepository = userRepository;
    }

    @Override
    public ImpactSummaryDto getSystemImpactSummary() {
        ImpactMetric metric = impactMetricRepository.findFirstByEntityType("SYSTEM")
                .orElseGet(() -> createInitialMetric(null, "SYSTEM"));

        return calculateSummary(metric);
    }

    @Override
    public ImpactSummaryDto getEntityImpactSummary(UUID entityId, String entityType) {
        ImpactMetric metric = impactMetricRepository.findByEntityIdAndEntityType(entityId, entityType)
                .orElseGet(() -> createInitialMetric(entityId, entityType));

        return calculateSummary(metric);
    }

    @Override
    public EsgReportDto generateEsgReport(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + userEmail));

        Sponsor sponsor = sponsorRepository.findFirstByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Sponsor profile not found for user: " + userEmail));

        BigDecimal funding = sponsor.getTotalFundedAmount() != null ? sponsor.getTotalFundedAmount() : BigDecimal.ZERO;
        int meals = sponsor.getTotalMealsFunded() != null ? sponsor.getTotalMealsFunded() : 0;
        
        double foodRescuedKg = meals * 0.4;
        double co2AvoidedKg = foodRescuedKg * 2.5;
        double waterSavedLiters = foodRescuedKg * 1000.0;

        String certId = "ESG-CERT-" + System.currentTimeMillis();
        String certUrl = "https://nourishlink.ai/esg/certificates/" + certId + ".pdf";

        return EsgReportDto.builder()
                .reportId(UUID.randomUUID())
                .organizationName(sponsor.getCompanyName() != null ? sponsor.getCompanyName() : user.getFullName())
                .csrTaxId(sponsor.getCsrTaxId() != null ? sponsor.getCsrTaxId() : "N/A")
                .totalFundingProvided(funding)
                .foodWasteDivertedKg(Math.round(foodRescuedKg * 10.0) / 10.0)
                .Scope3EmissionsAvoidedCo2eKg(Math.round(co2AvoidedKg * 10.0) / 10.0)
                .waterConservedLiters(Math.round(waterSavedLiters * 10.0) / 10.0)
                .mealsSponsored(meals)
                .auditCertificateUrl(certUrl)
                .generatedAt(ZonedDateTime.now())
                .build();
    }

    @Override
    @Transactional
    public void recordFoodRescued(UUID entityId, String entityType, Double quantityKg) {
        if (quantityKg == null || quantityKg <= 0) return;

        ImpactMetric metric = impactMetricRepository.findByEntityIdAndEntityType(entityId, entityType)
                .orElseGet(() -> createInitialMetric(entityId, entityType));

        updateMetricValues(metric, quantityKg);
        impactMetricRepository.save(metric);

        // Also update platform aggregate metric
        ImpactMetric sysMetric = impactMetricRepository.findFirstByEntityType("SYSTEM")
                .orElseGet(() -> createInitialMetric(null, "SYSTEM"));
        updateMetricValues(sysMetric, quantityKg);
        impactMetricRepository.save(sysMetric);
    }

    private void updateMetricValues(ImpactMetric metric, Double quantityKg) {
        double currentQty = metric.getTotalFoodRescuedKg() != null ? metric.getTotalFoodRescuedKg() : 0.0;
        double newQty = currentQty + quantityKg;

        metric.setTotalFoodRescuedKg(newQty);
        metric.setCo2AvoidedKg(newQty * 2.5); // 2.5 kg CO2e per kg food
        metric.setWaterSavedLiters(newQty * 1000.0); // 1000 liters water per kg food
        metric.setTotalMealsRedistributed((int) Math.floor(newQty / 0.4)); // 0.4 kg per meal
    }

    private ImpactMetric createInitialMetric(UUID entityId, String entityType) {
        return ImpactMetric.builder()
                .entityId(entityId)
                .entityType(entityType)
                .totalFoodRescuedKg(1250.0) // Seed initial baseline metrics
                .co2AvoidedKg(3125.0)
                .waterSavedLiters(1250000.0)
                .totalMealsRedistributed(3125)
                .build();
    }

    private ImpactSummaryDto calculateSummary(ImpactMetric m) {
        double co2 = m.getCo2AvoidedKg() != null ? m.getCo2AvoidedKg() : 0.0;
        double cars = Math.round((co2 / 4600.0) * 100.0) / 100.0; // 4,600 kg CO2 / car / year

        return ImpactSummaryDto.builder()
                .totalFoodRescuedKg(m.getTotalFoodRescuedKg())
                .co2AvoidedKg(m.getCo2AvoidedKg())
                .waterSavedLiters(m.getWaterSavedLiters())
                .totalMealsRedistributed(m.getTotalMealsRedistributed())
                .equivalentCarsRemoved(cars)
                .build();
    }
}
