package com.nourishlink.auth.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nourishlink.auth.dto.LoginRequest;
import com.nourishlink.auth.dto.RegisterRequest;
import com.nourishlink.user.entity.Role;
import com.nourishlink.user.repository.RoleRepository;
import com.nourishlink.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
public class AuthControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        if (!roleRepository.findByName("RESTAURANT_OWNER").isPresent()) {
            roleRepository.save(Role.builder().name("RESTAURANT_OWNER").description("Restaurant Owner").build());
        }
    }

    @Test
    void registerAndLogin_Success() throws Exception {
        RegisterRequest registerRequest = RegisterRequest.builder()
                .fullName("Taj Palace Hotel")
                .email("contact@tajpalace.com")
                .phoneNumber("+919123456789")
                .password("SecurePass123!")
                .role("RESTAURANT_OWNER")
                .build();

        mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(registerRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.email").value("contact@tajpalace.com"))
                .andExpect(jsonPath("$.data.accessToken").exists())
                .andExpect(jsonPath("$.data.refreshToken").exists());

        LoginRequest loginRequest = LoginRequest.builder()
                .email("contact@tajpalace.com")
                .password("SecurePass123!")
                .build();

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.email").value("contact@tajpalace.com"))
                .andExpect(jsonPath("$.data.accessToken").exists());
    }
}
