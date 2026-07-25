package com.nourishlink.order.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nourishlink.food.entity.FoodItem;
import com.nourishlink.food.repository.FoodItemRepository;
import com.nourishlink.ngo.entity.Ngo;
import com.nourishlink.ngo.repository.NgoRepository;
import com.nourishlink.order.dto.ClaimFoodRequest;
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

import java.time.ZonedDateTime;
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
class OrderControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private FoodItemRepository foodItemRepository;

    @Autowired
    private NgoRepository ngoRepository;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private ObjectMapper objectMapper;

    private String ngoAccessToken;
    private FoodItem availableFoodItem;

    @BeforeEach
    void setUp() {
        Role ngoRole = roleRepository.save(Role.builder().name("ROLE_NGO").description("NGO Role").build());
        Role ownerRole = roleRepository.save(Role.builder().name("ROLE_RESTAURANT_OWNER").description("Owner").build());

        User ngoUser = userRepository.save(User.builder()
                .fullName("Robin Hood Army Admin")
                .email("mumbai@robinhoodarmy.com")
                .phoneNumber("+919876500000")
                .passwordHash("hashedpass")
                .roles(Set.of(ngoRole))
                .isActive(true)
                .build());

        Ngo ngo = ngoRepository.save(Ngo.builder()
                .user(ngoUser)
                .organizationName("Robin Hood Army Mumbai")
                .ngoRegistrationNumber("RHA-MH-2024")
                .capacityPeople(500)
                .address("Bandra West")
                .city("Mumbai")
                .latitude(19.0596)
                .longitude(72.8295)
                .isVerified(true)
                .build());

        User owner = userRepository.save(User.builder()
                .fullName("Chef Sanjeev")
                .email("chef@yellowchilli.com")
                .phoneNumber("+919876511111")
                .passwordHash("hashedpass")
                .roles(Set.of(ownerRole))
                .isActive(true)
                .build());

        Restaurant restaurant = restaurantRepository.save(Restaurant.builder()
                .owner(owner)
                .name("The Yellow Chilli")
                .address("Powai, Mumbai")
                .city("Mumbai")
                .state("Maharashtra")
                .pincode("400076")
                .contactPhone("+919876511111")
                .latitude(19.1176)
                .longitude(72.9060)
                .fssaiLicense("11521001000999")
                .rating(4.7)
                .isVerified(true)
                .build());

        availableFoodItem = foodItemRepository.save(FoodItem.builder()
                .restaurant(restaurant)
                .title("Kadhai Paneer & Naan")
                .category("MEALS")
                .quantityKg(12.0)
                .servingsCount(30)
                .preparedTime(ZonedDateTime.now())
                .expiryTime(ZonedDateTime.now().plusHours(5))
                .status("AVAILABLE")
                .build());

        ngoAccessToken = jwtTokenProvider.generateAccessToken(ngoUser.getEmail(), List.of("ROLE_NGO"));
    }

    @Test
    @DisplayName("POST /api/v1/orders/claim - Success")
    void claimFood_Success() throws Exception {
        ClaimFoodRequest request = new ClaimFoodRequest();
        request.setFoodItemId(availableFoodItem.getId());

        mockMvc.perform(post("/api/v1/orders/claim")
                        .header("Authorization", "Bearer " + ngoAccessToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.orderStatus").value("RESERVED"))
                .andExpect(jsonPath("$.data.foodTitle").value("Kadhai Paneer & Naan"));
    }

    @Test
    @DisplayName("GET /api/v1/orders/ngo-my-claims - Success")
    void getMyClaims_Success() throws Exception {
        mockMvc.perform(get("/api/v1/orders/ngo-my-claims")
                        .header("Authorization", "Bearer " + ngoAccessToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }
}
