package com.nourishlink.admin.controller;

import com.nourishlink.admin.dto.AuditLogDto;
import com.nourishlink.admin.dto.UserAdminStatusRequestDto;
import com.nourishlink.admin.service.AdminService;
import com.nourishlink.common.dto.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/verify-restaurant/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> verifyRestaurant(
            @PathVariable UUID id,
            Principal principal) {
        adminService.verifyRestaurant(id, principal.getName());
        return ResponseEntity.ok(ApiResponse.success("Restaurant verified successfully", null));
    }

    @PostMapping("/verify-ngo/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> verifyNgo(
            @PathVariable UUID id,
            Principal principal) {
        adminService.verifyNgo(id, principal.getName());
        return ResponseEntity.ok(ApiResponse.success("NGO verified successfully", null));
    }

    @PatchMapping("/users/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> updateUserStatus(
            @PathVariable UUID id,
            @Valid @RequestBody UserAdminStatusRequestDto request,
            Principal principal) {
        adminService.updateUserStatus(id, request, principal.getName());
        return ResponseEntity.ok(ApiResponse.success("User status updated", null));
    }

    @GetMapping("/audit-logs")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<AuditLogDto>>> getAuditLogs() {
        List<AuditLogDto> logs = adminService.getAuditLogs();
        return ResponseEntity.ok(ApiResponse.success(logs));
    }
}
