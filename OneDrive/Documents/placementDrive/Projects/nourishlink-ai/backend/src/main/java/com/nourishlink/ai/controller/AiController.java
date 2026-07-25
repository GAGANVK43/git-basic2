package com.nourishlink.ai.controller;

import com.nourishlink.ai.service.AiIntegrationService;
import com.nourishlink.common.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/ai")
@Tag(name = "AI & ML Intelligence API", description = "Endpoints for Freshness Scoring, Smart NGO Matching, Route Optimization & Carbon Impact")
public class AiController {

    private final AiIntegrationService aiIntegrationService;

    public AiController(AiIntegrationService aiIntegrationService) {
        this.aiIntegrationService = aiIntegrationService;
    }

    @PostMapping("/predict-freshness")
    @Operation(summary = "Predict food freshness score (0-100) & FSSAI safety window")
    public ResponseEntity<ApiResponse<Map<String, Object>>> predictFreshness(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = aiIntegrationService.predictFreshness(request);
        return ResponseEntity.ok(ApiResponse.success("Freshness prediction calculated", response));
    }

    @PostMapping("/recommend-ngo")
    @Operation(summary = "Recommend top matching NGOs based on capacity, distance & urgency")
    public ResponseEntity<ApiResponse<Object>> recommendNgo(@RequestBody Map<String, Object> request) {
        Object response = aiIntegrationService.recommendNgo(request);
        return ResponseEntity.ok(ApiResponse.success("NGO recommendations calculated", response));
    }

    @PostMapping("/calculate-carbon")
    @Operation(summary = "Calculate ESG environmental carbon impact (CO2, water, landfill avoided)")
    public ResponseEntity<ApiResponse<Map<String, Object>>> calculateCarbon(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = aiIntegrationService.calculateCarbon(request);
        return ResponseEntity.ok(ApiResponse.success("Carbon impact report generated", response));
    }
}
