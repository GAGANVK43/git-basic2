package com.nourishlink.notification.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nourishlink.notification.dto.SendNotificationRequestDto;
import com.nourishlink.notification.entity.Notification;
import com.nourishlink.notification.repository.NotificationRepository;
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

import java.util.List;
import java.util.Set;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class NotificationControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private ObjectMapper objectMapper;

    private User recipient;
    private String userToken;

    @BeforeEach
    void setUp() {
        Role ngoRole = roleRepository.save(Role.builder().name("ROLE_NGO").description("NGO").build());

        recipient = userRepository.save(User.builder()
                .fullName("Seva Trust NGO")
                .email("seva@trust.org")
                .phoneNumber("+919876543333")
                .passwordHash("hashedpass")
                .roles(Set.of(ngoRole))
                .isActive(true)
                .build());

        userToken = jwtTokenProvider.generateAccessToken(recipient.getEmail(), List.of("ROLE_NGO"));

        notificationRepository.save(Notification.builder()
                .user(recipient)
                .title("Volunteer En Route")
                .message("Driver Rajesh is picking up your order.")
                .channel("IN_APP")
                .type("DELIVERY_DISPATCHED")
                .build());
    }

    @Test
    @DisplayName("GET /api/v1/notifications/my-notifications - Success")
    void getMyNotifications_Success() throws Exception {
        mockMvc.perform(get("/api/v1/notifications/my-notifications")
                        .header("Authorization", "Bearer " + userToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].title").value("Volunteer En Route"));
    }

    @Test
    @DisplayName("POST /api/v1/notifications/send - Success")
    void sendNotification_Success() throws Exception {
        SendNotificationRequestDto req = new SendNotificationRequestDto(
                recipient.getId(),
                "Payment Received",
                "₹5000 CSR Grant Credited",
                "SMS",
                "PAYMENT_RECEIVED"
        );

        mockMvc.perform(post("/api/v1/notifications/send")
                        .header("Authorization", "Bearer " + userToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.channel").value("SMS"));
    }
}
