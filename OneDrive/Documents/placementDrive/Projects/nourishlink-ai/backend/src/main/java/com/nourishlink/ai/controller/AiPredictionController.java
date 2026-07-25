package com.nourishlink.ai.controller;

import com.nourishlink.ai.dto.DynamicPricingRequestDto;
import com.nourishlink.ai.dto.DynamicPricingResponseDto;
import com.nourishlink.ai.dto.PredictionRequestDto;
import com.nourishlink.ai.dto.PredictionResponseDto;
import com.nourishlink.ai.service.AiPredictionService;
import com.nourishlink.common.dto.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/ai")
public class AiPredictionController {

    private final AiPredictionService aiPredictionService;

    public AiPredictionController(AiPredictionService aiPredictionService) {
        this.aiPredictionService = aiPredictionService;
    }

    @PostMapping("/predict-surplus")
    public ResponseEntity<ApiResponse<PredictionResponseDto>> predictSurplus(
            @Valid @RequestBody PredictionRequestDto request) {
        PredictionResponseDto response = aiPredictionService.predictSurplus(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("AI surplus forecast calculated successfully", response));
    }

    @PostMapping("/dynamic-price")
    public ResponseEntity<ApiResponse<DynamicPricingResponseDto>> calculateDynamicPrice(
            @Valid @RequestBody DynamicPricingRequestDto request) {
        DynamicPricingResponseDto response = aiPredictionService.calculateDynamicPricing(request);
        return ResponseEntity.ok(ApiResponse.success("Dynamic price decay calculated", response));
    }

    @GetMapping("/predictions/restaurant/{restaurantId}")
    public ResponseEntity<ApiResponse<List<PredictionResponseDto>>> getRestaurantPredictions(
            @PathVariable UUID restaurantId) {
        List<PredictionResponseDto> history = aiPredictionService.getRestaurantPredictionHistory(restaurantId);
        return ResponseEntity.ok(ApiResponse.success(history));
    }
}
