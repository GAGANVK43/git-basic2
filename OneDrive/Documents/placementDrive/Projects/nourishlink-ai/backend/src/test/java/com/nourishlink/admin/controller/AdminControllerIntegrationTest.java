package com.nourishlink.admin.controller;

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
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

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
class AdminControllerIntegrationTest {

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

    private String adminToken;
    private Restaurant restaurant;

    @BeforeEach
    void setUp() {
        Role adminRole = roleRepository.save(Role.builder().name("ROLE_ADMIN").description("Admin").build());
        Role restRole = roleRepository.save(Role.builder().name("ROLE_RESTAURANT").description("Restaurant").build());

        User adminUser = userRepository.save(User.builder()
                .fullName("System Admin")
                .email("admin@nourishlink.ai")
                .phoneNumber("+919999911111")
                .passwordHash("hashedpass")
                .roles(Set.of(adminRole))
                .isActive(true)
                .build());

        User owner = userRepository.save(User.builder()
                .fullName("Chef Vikas")
                .email("vikas@chef.com")
                .phoneNumber("+919876522222")
                .passwordHash("hashedpass")
                .roles(Set.of(restRole))
                .isActive(true)
                .build());

        restaurant = restaurantRepository.save(Restaurant.builder()
                .name("Junoon Restaurant")
                .owner(owner)
                .address("10 BKC")
                .city("Mumbai")
                .state("Maharashtra")
                .pincode("400051")
                .contactPhone("+919876522222")
                .fssaiLicense("FSSAI-5544332211")
                .latitude(19.0600)
                .longitude(72.8600)
                .isVerified(false)
                .build());

        adminToken = jwtTokenProvider.generateAccessToken(adminUser.getEmail(), List.of("ROLE_ADMIN"));
    }

    @Test
    @DisplayName("POST /api/v1/admin/verify-restaurant/{id} - Success")
    void verifyRestaurant_Success() throws Exception {
        mockMvc.perform(post("/api/v1/admin/verify-restaurant/" + restaurant.getId())
                        .header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }

    @Test
    @DisplayName("GET /api/v1/admin/audit-logs - Success")
    void getAuditLogs_Success() throws Exception {
        mockMvc.perform(get("/api/v1/admin/audit-logs")
                        .header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }
}
