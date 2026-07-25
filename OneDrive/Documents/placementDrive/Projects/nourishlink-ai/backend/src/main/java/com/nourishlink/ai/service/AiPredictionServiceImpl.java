package com.nourishlink.ai.service;

import com.nourishlink.ai.dto.DynamicPricingRequestDto;
import com.nourishlink.ai.dto.DynamicPricingResponseDto;
import com.nourishlink.ai.dto.PredictionRequestDto;
import com.nourishlink.ai.dto.PredictionResponseDto;
import com.nourishlink.ai.entity.SurplusPrediction;
import com.nourishlink.ai.repository.SurplusPredictionRepository;
import com.nourishlink.common.exception.ResourceNotFoundException;
import com.nourishlink.restaurant.entity.Restaurant;
import com.nourishlink.restaurant.repository.RestaurantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AiPredictionServiceImpl implements AiPredictionService {

    private final SurplusPredictionRepository predictionRepository;
    private final RestaurantRepository restaurantRepository;

    public AiPredictionServiceImpl(
            SurplusPredictionRepository predictionRepository,
            RestaurantRepository restaurantRepository) {
        this.predictionRepository = predictionRepository;
        this.restaurantRepository = restaurantRepository;
    }

    @Override
    @Transactional
    public PredictionResponseDto predictSurplus(PredictionRequestDto request) {
        Restaurant restaurant = restaurantRepository.findById(request.getRestaurantId())
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with ID: " + request.getRestaurantId()));

        int baseDailyServings = request.getEstimatedDailyServings() != null ? request.getEstimatedDailyServings() : 150;
        
        // AI Surplus Prediction Model Heuristics
        double surplusFactor;
        double categoryCoeff;
        switch (request.getFoodCategory().toUpperCase()) {
            case "BAKERY":
                surplusFactor = 0.18;
                categoryCoeff = 120.0; // ₹120 base/kg
                break;
            case "COOKED_MEAL":
                surplusFactor = 0.12;
                categoryCoeff = 80.0; // ₹80 base/kg
                break;
            case "PRODUCE":
                surplusFactor = 0.22;
                categoryCoeff = 40.0; // ₹40 base/kg
                break;
            case "DAIRY":
                surplusFactor = 0.08;
                categoryCoeff = 90.0; // ₹90 base/kg
                break;
            default:
                surplusFactor = 0.15;
                categoryCoeff = 60.0;
                break;
        }

        double predictedQtyKg = Math.round(baseDailyServings * surplusFactor * 0.4 * 100.0) / 100.0; // 0.4 kg/serving
        if (predictedQtyKg < 1.0) predictedQtyKg = 1.0;

        double confidenceScore = 0.88; // 88% model confidence
        BigDecimal recommendedPrice = BigDecimal.valueOf(categoryCoeff * 0.4).setScale(2, RoundingMode.HALF_UP);
        ZonedDateTime predictedExpiry = ZonedDateTime.now().plusHours(6);

        SurplusPrediction prediction = SurplusPrediction.builder()
                .restaurant(restaurant)
                .foodCategory(request.getFoodCategory())
                .predictedQuantityKg(predictedQtyKg)
                .confidenceScore(confidenceScore)
                .recommendedPricePerKg(recommendedPrice)
                .predictedExpiryTime(predictedExpiry)
                .build();

        SurplusPrediction saved = predictionRepository.save(prediction);
        return mapToDto(saved);
    }

    @Override
    public DynamicPricingResponseDto calculateDynamicPricing(DynamicPricingRequestDto request) {
        ZonedDateTime now = ZonedDateTime.now();
        ZonedDateTime prepTime = request.getPreparedTime() != null ? request.getPreparedTime() : now.minusHours(2);
        ZonedDateTime expTime = request.getExpiryTime() != null ? request.getExpiryTime() : now.plusHours(4);

        double totalLifetimeHours = Math.max(1.0, Duration.between(prepTime, expTime).toMinutes() / 60.0);
        double remainingHours = Math.max(0.1, Duration.between(now, expTime).toMinutes() / 60.0);

        // Price Decay Formula: P_decay = P_base * (RemainingHours / TotalHours) ^ 0.85
        double decayRatio = Math.pow(Math.min(1.0, remainingHours / totalLifetimeHours), 0.85);
        BigDecimal basePrice = request.getBasePricePerKg();

        BigDecimal dynamicPrice = basePrice.multiply(BigDecimal.valueOf(decayRatio)).setScale(2, RoundingMode.HALF_UP);
        
        // Cap dynamic price to minimum zero or free NGO listing threshold
        if (dynamicPrice.compareTo(BigDecimal.ZERO) < 0) {
            dynamicPrice = BigDecimal.ZERO;
        }

        double discountPct = 0.0;
        if (basePrice.compareTo(BigDecimal.ZERO) > 0) {
            discountPct = Math.round((1.0 - (dynamicPrice.doubleValue() / basePrice.doubleValue())) * 100.0 * 10.0) / 10.0;
        }

        String strategy;
        if (discountPct >= 70.0) {
            strategy = "CRITICAL EXPIRED SOON: Free NGO Redistribution Triggered";
        } else if (discountPct >= 40.0) {
            strategy = "DEEP DISCOUNT: Flash Sale for Rapid Community Pickup";
        } else if (discountPct >= 15.0) {
            strategy = "MODERATE DISCOUNT: Standard Surplus Incentive";
        } else {
            strategy = "FRESH SURPLUS: Standard Listing Price";
        }

        return DynamicPricingResponseDto.builder()
                .originalBasePrice(basePrice)
                .calculatedDynamicPrice(dynamicPrice)
                .discountPercentage(discountPct)
                .hoursRemaining(Math.round(remainingHours * 10.0) / 10.0)
                .priceStrategyRecommendation(strategy)
                .build();
    }

    @Override
    public List<PredictionResponseDto> getRestaurantPredictionHistory(UUID restaurantId) {
        return predictionRepository.findByRestaurantIdOrderByCreatedAtDesc(restaurantId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private PredictionResponseDto mapToDto(SurplusPrediction p) {
        return PredictionResponseDto.builder()
                .id(p.getId())
                .restaurantId(p.getRestaurant().getId())
                .restaurantName(p.getRestaurant().getName())
                .foodCategory(p.getFoodCategory())
                .predictedQuantityKg(p.getPredictedQuantityKg())
                .confidenceScore(p.getConfidenceScore())
                .recommendedPricePerKg(p.getRecommendedPricePerKg())
                .predictedExpiryTime(p.getPredictedExpiryTime())
                .createdAt(p.getCreatedAt())
                .build();
    }
}
