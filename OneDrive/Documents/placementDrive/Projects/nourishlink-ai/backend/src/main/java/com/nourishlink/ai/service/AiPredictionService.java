package com.nourishlink.ai.service;

import com.nourishlink.ai.dto.DynamicPricingRequestDto;
import com.nourishlink.ai.dto.DynamicPricingResponseDto;
import com.nourishlink.ai.dto.PredictionRequestDto;
import com.nourishlink.ai.dto.PredictionResponseDto;

import java.util.List;
import java.util.UUID;

public interface AiPredictionService {
    PredictionResponseDto predictSurplus(PredictionRequestDto request);
    DynamicPricingResponseDto calculateDynamicPricing(DynamicPricingRequestDto request);
    List<PredictionResponseDto> getRestaurantPredictionHistory(UUID restaurantId);
}
