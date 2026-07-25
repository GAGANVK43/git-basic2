package com.nourishlink.ai.service;

import com.nourishlink.ai.dto.DynamicPricingRequestDto;
import com.nourishlink.ai.dto.DynamicPricingResponseDto;
import com.nourishlink.ai.dto.PredictionRequestDto;
import com.nourishlink.ai.dto.PredictionResponseDto;
import com.nourishlink.ai.entity.SurplusPrediction;
import com.nourishlink.ai.repository.SurplusPredictionRepository;
import com.nourishlink.restaurant.entity.Restaurant;
import com.nourishlink.restaurant.repository.RestaurantRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AiPredictionServiceTest {

    @Mock
    private SurplusPredictionRepository predictionRepository;

    @Mock
    private RestaurantRepository restaurantRepository;

    @InjectMocks
    private AiPredictionServiceImpl aiPredictionService;

    private Restaurant restaurant;

    @BeforeEach
    void setUp() {
        restaurant = Restaurant.builder()
                .name("Grand Hyatt Buffet")
                .address("100 BKC Road")
                .city("Mumbai")
                .state("Maharashtra")
                .pincode("400051")
                .contactPhone("+919988776655")
                .fssaiLicense("FSSAI-1122334455")
                .latitude(19.0600)
                .longitude(72.8600)
                .build();
        restaurant.setId(UUID.randomUUID());
    }

    @Test
    @DisplayName("predictSurplus - Calculates AI Surplus Volume & Confidence")
    void predictSurplus_Success() {
        PredictionRequestDto req = new PredictionRequestDto(restaurant.getId(), "BAKERY", 200);

        when(restaurantRepository.findById(restaurant.getId())).thenReturn(Optional.of(restaurant));
        when(predictionRepository.save(any(SurplusPrediction.class))).thenAnswer(i -> {
            SurplusPrediction sp = i.getArgument(0);
            sp.setId(UUID.randomUUID());
            return sp;
        });

        PredictionResponseDto dto = aiPredictionService.predictSurplus(req);

        assertThat(dto).isNotNull();
        assertThat(dto.getFoodCategory()).isEqualTo("BAKERY");
        assertThat(dto.getPredictedQuantityKg()).isGreaterThan(0.0);
        assertThat(dto.getConfidenceScore()).isEqualTo(0.88);
        verify(predictionRepository, times(1)).save(any(SurplusPrediction.class));
    }

    @Test
    @DisplayName("calculateDynamicPricing - Applies Decay Curve Discount")
    void calculateDynamicPricing_Success() {
        ZonedDateTime now = ZonedDateTime.now();
        DynamicPricingRequestDto req = new DynamicPricingRequestDto(
                new BigDecimal("100.00"),
                now.minusHours(5),
                now.plusHours(1) // 1 hour remaining out of 6 total
        );

        DynamicPricingResponseDto res = aiPredictionService.calculateDynamicPricing(req);

        assertThat(res).isNotNull();
        assertThat(res.getCalculatedDynamicPrice()).isLessThan(new BigDecimal("100.00"));
        assertThat(res.getDiscountPercentage()).isGreaterThan(50.0);
        assertThat(res.getPriceStrategyRecommendation()).contains("CRITICAL EXPIRED SOON");
    }
}
