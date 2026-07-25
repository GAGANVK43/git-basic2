package com.nourishlink.auth.service;

import com.nourishlink.auth.dto.AuthResponse;
import com.nourishlink.auth.dto.LoginRequest;
import com.nourishlink.auth.dto.RefreshTokenRequest;
import com.nourishlink.auth.dto.RegisterRequest;
import com.nourishlink.auth.entity.RefreshToken;
import com.nourishlink.auth.repository.RefreshTokenRepository;
import com.nourishlink.common.exception.UnauthorizedException;
import com.nourishlink.security.JwtTokenProvider;
import com.nourishlink.user.entity.Role;
import com.nourishlink.user.entity.User;
import com.nourishlink.user.repository.RoleRepository;
import com.nourishlink.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.ZonedDateTime;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private RefreshTokenRepository refreshTokenRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtTokenProvider jwtTokenProvider;

    @InjectMocks
    private AuthService authService;

    private Role testRole;
    private User testUser;

    @BeforeEach
    void setUp() {
        testRole = Role.builder()
                .id(UUID.randomUUID())
                .name("RESTAURANT_OWNER")
                .description("Restaurant Owner Role")
                .build();

        testUser = User.builder()
                .fullName("Grand Hyatt Restaurant")
                .email("contact@grandhyatt.com")
                .phoneNumber("+919876543210")
                .passwordHash("encoded_password")
                .roles(Set.of(testRole))
                .isActive(true)
                .build();
    }

    @Test
    void register_Success() {
        RegisterRequest request = RegisterRequest.builder()
                .fullName("Grand Hyatt Restaurant")
                .email("contact@grandhyatt.com")
                .phoneNumber("+919876543210")
                .password("Password123!@#")
                .role("RESTAURANT_OWNER")
                .build();

        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(userRepository.existsByPhoneNumber(anyString())).thenReturn(false);
        when(roleRepository.findByName("RESTAURANT_OWNER")).thenReturn(Optional.of(testRole));
        when(passwordEncoder.encode(anyString())).thenReturn("encoded_password");
        when(userRepository.save(any(User.class))).thenReturn(testUser);
        when(jwtTokenProvider.generateAccessToken(anyString(), any())).thenReturn("mock_access_token");
        when(jwtTokenProvider.generateRefreshToken(anyString())).thenReturn("mock_refresh_token");

        AuthResponse response = authService.register(request);

        assertNotNull(response);
        assertEquals("contact@grandhyatt.com", response.getEmail());
        assertEquals("mock_access_token", response.getAccessToken());
        verify(userRepository, times(1)).save(any(User.class));
        verify(refreshTokenRepository, times(1)).save(any(RefreshToken.class));
    }

    @Test
    void login_InvalidPassword_ThrowsException() {
        LoginRequest request = LoginRequest.builder()
                .email("contact@grandhyatt.com")
                .password("WrongPassword")
                .build();

        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(testUser));
        when(passwordEncoder.matches(anyString(), anyString())).thenReturn(false);

        assertThrows(UnauthorizedException.class, () -> authService.login(request));
    }

    @Test
    void refreshToken_Success() {
        RefreshToken tokenEntity = RefreshToken.builder()
                .id(UUID.randomUUID())
                .token("valid_refresh_token")
                .user(testUser)
                .expiresAt(ZonedDateTime.now().plusDays(1))
                .build();

        RefreshTokenRequest request = RefreshTokenRequest.builder()
                .refreshToken("valid_refresh_token")
                .build();

        when(refreshTokenRepository.findByToken("valid_refresh_token")).thenReturn(Optional.of(tokenEntity));
        when(jwtTokenProvider.generateAccessToken(anyString(), any())).thenReturn("new_access_token");
        when(jwtTokenProvider.generateRefreshToken(anyString())).thenReturn("new_refresh_token");

        AuthResponse response = authService.refreshToken(request);

        assertNotNull(response);
        assertEquals("new_access_token", response.getAccessToken());
        assertEquals("new_refresh_token", response.getRefreshToken());
        verify(refreshTokenRepository, times(1)).delete(tokenEntity);
        verify(refreshTokenRepository, times(1)).save(any(RefreshToken.class));
    }
}
