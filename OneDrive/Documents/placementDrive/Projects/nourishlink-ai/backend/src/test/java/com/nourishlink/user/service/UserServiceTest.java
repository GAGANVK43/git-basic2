package com.nourishlink.user.service;

import com.nourishlink.common.exception.ResourceNotFoundException;
import com.nourishlink.user.dto.UpdateUserRequest;
import com.nourishlink.user.dto.UserResponse;
import com.nourishlink.user.entity.Role;
import com.nourishlink.user.entity.User;
import com.nourishlink.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    private User testUser;

    @BeforeEach
    void setUp() {
        Role role = Role.builder()
                .id(UUID.randomUUID())
                .name("NGO")
                .description("NGO Role")
                .build();

        testUser = User.builder()
                .fullName("Akshaya Patra NGO")
                .email("ngo@akshayapatra.org")
                .phoneNumber("+919999988888")
                .passwordHash("hashed_password")
                .roles(Set.of(role))
                .isActive(true)
                .build();
    }

    @Test
    void getUserProfile_Success() {
        when(userRepository.findByEmail("ngo@akshayapatra.org")).thenReturn(Optional.of(testUser));

        UserResponse response = userService.getUserProfile("ngo@akshayapatra.org");

        assertNotNull(response);
        assertEquals("Akshaya Patra NGO", response.getFullName());
        assertEquals("ngo@akshayapatra.org", response.getEmail());
    }

    @Test
    void getUserProfile_NotFound_ThrowsException() {
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> userService.getUserProfile("unknown@ngo.org"));
    }

    @Test
    void updateUserProfile_Success() {
        UpdateUserRequest request = UpdateUserRequest.builder()
                .fullName("Akshaya Patra Foundation")
                .phoneNumber("+919999988888")
                .build();

        when(userRepository.findByEmail("ngo@akshayapatra.org")).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        UserResponse response = userService.updateUserProfile("ngo@akshayapatra.org", request);

        assertNotNull(response);
        verify(userRepository, times(1)).save(testUser);
    }
}
