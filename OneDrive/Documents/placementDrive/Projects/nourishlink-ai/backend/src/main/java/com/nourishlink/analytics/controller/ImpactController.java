package com.nourishlink.analytics.controller;

import com.nourishlink.analytics.dto.EsgReportDto;
import com.nourishlink.analytics.dto.ImpactSummaryDto;
import com.nourishlink.analytics.service.ImpactService;
import com.nourishlink.common.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/analytics")
public class ImpactController {

    private final ImpactService impactService;

    public ImpactController(ImpactService impactService) {
        this.impactService = impactService;
    }

    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<ImpactSummaryDto>> getSystemImpactSummary() {
        ImpactSummaryDto summary = impactService.getSystemImpactSummary();
        return ResponseEntity.ok(ApiResponse.success(summary));
    }

    @GetMapping("/entity/{entityId}")
    public ResponseEntity<ApiResponse<ImpactSummaryDto>> getEntityImpactSummary(
            @PathVariable UUID entityId,
            @RequestParam(defaultValue = "RESTAURANT") String entityType) {
        ImpactSummaryDto summary = impactService.getEntityImpactSummary(entityId, entityType);
        return ResponseEntity.ok(ApiResponse.success(summary));
    }

    @GetMapping("/esg-report")
    public ResponseEntity<ApiResponse<EsgReportDto>> generateEsgReport(Principal principal) {
        EsgReportDto report = impactService.generateEsgReport(principal.getName());
        return ResponseEntity.ok(ApiResponse.success("ESG Compliance Report generated", report));
    }
}
