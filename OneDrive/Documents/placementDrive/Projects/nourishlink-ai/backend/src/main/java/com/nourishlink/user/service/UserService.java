package com.nourishlink.user.service;

import com.nourishlink.user.dto.ChangePasswordRequest;
import com.nourishlink.user.dto.UpdateUserRequest;
import com.nourishlink.user.dto.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface UserService {

    UserResponse getUserProfile(String email);

    UserResponse getUserById(UUID id);

    UserResponse updateUserProfile(String email, UpdateUserRequest request);

    void changePassword(String email, ChangePasswordRequest request);

    Page<UserResponse> getAllUsers(Pageable pageable);

    UserResponse updateUserStatus(UUID id, boolean isActive);
}
