package com.nourishlink.analytics.service;

import com.nourishlink.analytics.dto.EsgReportDto;
import com.nourishlink.analytics.dto.ImpactSummaryDto;

import java.util.UUID;

public interface ImpactService {
    ImpactSummaryDto getSystemImpactSummary();
    ImpactSummaryDto getEntityImpactSummary(UUID entityId, String entityType);
    EsgReportDto generateEsgReport(String userEmail);
    void recordFoodRescued(UUID entityId, String entityType, Double quantityKg);
}
