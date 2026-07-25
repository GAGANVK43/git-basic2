package com.nourishlink.food.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nourishlink.food.dto.CreateFoodRequest;
import com.nourishlink.restaurant.entity.Restaurant;
import com.nourishlink.restaurant.repository.RestaurantRepository;
import com.nourishlink.security.JwtTokenProvider;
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
import java.util.List;
import java.util.Set;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class FoodControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private ObjectMapper objectMapper;

    private String accessToken;
    private Restaurant restaurant;

    @BeforeEach
    void setUp() {
        Role role = roleRepository.save(Role.builder().name("ROLE_RESTAURANT_OWNER").description("Owner").build());

        User owner = userRepository.save(User.builder()
                .fullName("Chef Anand")
                .email("anand@taj.com")
                .phoneNumber("+919111122222")
                .passwordHash("hashedpass")
                .roles(Set.of(role))
                .isActive(true)
                .build());

        restaurant = restaurantRepository.save(Restaurant.builder()
                .owner(owner)
                .name("Taj Mahal Palace")
                .address("Colaba, Mumbai")
                .city("Mumbai")
                .state("Maharashtra")
                .pincode("400001")
                .contactPhone("+919111122222")
                .latitude(18.9220)
                .longitude(72.8332)
                .fssaiLicense("11521001000123")
                .rating(4.8)
                .isVerified(true)
                .build());

        accessToken = jwtTokenProvider.generateAccessToken(owner.getEmail(), List.of("ROLE_RESTAURANT_OWNER"));
    }

    @Test
    @DisplayName("POST /api/v1/food-items - Success")
    void createFoodItem_Success() throws Exception {
        CreateFoodRequest request = new CreateFoodRequest();
        request.setRestaurantId(restaurant.getId());
        request.setTitle("Paneer Tikka Gravy");
        request.setCategory("CURRY");
        request.setCuisine("North Indian");
        request.setVeg(true);
        request.setQuantityKg(8.0);
        request.setServingsCount(20);
        request.setExpiryHoursLeft(8);
        request.setPricePerKg(BigDecimal.ZERO);

        mockMvc.perform(post("/api/v1/food-items")
                        .header("Authorization", "Bearer " + accessToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.title").value("Paneer Tikka Gravy"))
                .andExpect(jsonPath("$.data.servingsCount").value(20));
    }

    @Test
    @DisplayName("GET /api/v1/food-items/available - Returns List")
    void getAvailableFoodItems_Success() throws Exception {
        mockMvc.perform(get("/api/v1/food-items/available"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }
}
