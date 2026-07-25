package com.nourishlink.ai.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nourishlink.ai.dto.DynamicPricingRequestDto;
import com.nourishlink.ai.dto.PredictionRequestDto;
import com.nourishlink.restaurant.entity.Restaurant;
import com.nourishlink.restaurant.repository.RestaurantRepository;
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
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.Set;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class AiPredictionControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Restaurant restaurant;

    @BeforeEach
    void setUp() {
        Role restRole = roleRepository.save(Role.builder().name("ROLE_RESTAURANT").description("Rest").build());

        User owner = userRepository.save(User.builder()
                .fullName("Chef Sanjeev")
                .email("chef@sanjeev.com")
                .phoneNumber("+919876599999")
                .passwordHash("hashedpass")
                .roles(Set.of(restRole))
                .isActive(true)
                .build());

        restaurant = restaurantRepository.save(Restaurant.builder()
                .name("Yellow Chilli")
                .owner(owner)
                .address("50 JVPD Scheme")
                .city("Mumbai")
                .state("Maharashtra")
                .pincode("400049")
                .contactPhone("+919876599999")
                .fssaiLicense("FSSAI-9988776655")
                .latitude(19.1100)
                .longitude(72.8300)
                .build());
    }

    @Test
    @DisplayName("POST /api/v1/ai/predict-surplus - Success")
    void predictSurplus_Success() throws Exception {
        PredictionRequestDto req = new PredictionRequestDto(restaurant.getId(), "COOKED_MEAL", 180);

        mockMvc.perform(post("/api/v1/ai/predict-surplus")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.foodCategory").value("COOKED_MEAL"))
                .andExpect(jsonPath("$.data.confidenceScore").value(0.88));
    }

    @Test
    @DisplayName("POST /api/v1/ai/dynamic-price - Success")
    void calculateDynamicPrice_Success() throws Exception {
        ZonedDateTime now = ZonedDateTime.now();
        DynamicPricingRequestDto req = new DynamicPricingRequestDto(
                new BigDecimal("150.00"),
                now.minusHours(3),
                now.plusHours(2)
        );

        mockMvc.perform(post("/api/v1/ai/dynamic-price")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.originalBasePrice").value(150.00));
    }
}
