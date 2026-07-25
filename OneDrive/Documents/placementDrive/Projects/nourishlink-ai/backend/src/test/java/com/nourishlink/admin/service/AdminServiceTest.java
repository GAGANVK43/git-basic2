package com.nourishlink.admin.service;

import com.nourishlink.admin.entity.AuditLog;
import com.nourishlink.admin.repository.AuditLogRepository;
import com.nourishlink.restaurant.entity.Restaurant;
import com.nourishlink.restaurant.repository.RestaurantRepository;
import com.nourishlink.user.entity.User;
import com.nourishlink.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdminServiceTest {

    @Mock
    private AuditLogRepository auditLogRepository;

    @Mock
    private RestaurantRepository restaurantRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AdminServiceImpl adminService;

    private Restaurant restaurant;
    private User adminUser;

    @BeforeEach
    void setUp() {
        adminUser = User.builder()
                .fullName("Super Admin")
                .email("admin@nourishlink.ai")
                .phoneNumber("+919999999999")
                .build();
        adminUser.setId(UUID.randomUUID());

        restaurant = Restaurant.builder()
                .name("Star Fine Dining")
                .fssaiLicense("FSSAI-888777666")
                .address("BKC Complex")
                .city("Mumbai")
                .state("Maharashtra")
                .pincode("400051")
                .contactPhone("+919876500000")
                .latitude(19.0600)
                .longitude(72.8600)
                .isVerified(false)
                .build();
        restaurant.setId(UUID.randomUUID());
    }

    @Test
    @DisplayName("verifyRestaurant - Updates Verified Flag & Creates Audit Log")
    void verifyRestaurant_Success() {
        when(restaurantRepository.findById(restaurant.getId())).thenReturn(Optional.of(restaurant));
        when(userRepository.findByEmail(adminUser.getEmail())).thenReturn(Optional.of(adminUser));

        adminService.verifyRestaurant(restaurant.getId(), adminUser.getEmail());

        assertThat(restaurant.isVerified()).isTrue();
        verify(restaurantRepository, times(1)).save(restaurant);
        verify(auditLogRepository, times(1)).save(any(AuditLog.class));
    }
}
