package com.nourishlink.admin.service;

import com.nourishlink.admin.dto.AuditLogDto;
import com.nourishlink.admin.dto.UserAdminStatusRequestDto;

import java.util.List;
import java.util.UUID;

public interface AdminService {
    void verifyRestaurant(UUID restaurantId, String adminEmail);
    void verifyNgo(UUID ngoId, String adminEmail);
    void updateUserStatus(UUID userId, UserAdminStatusRequestDto request, String adminEmail);
    List<AuditLogDto> getAuditLogs();
    void logAction(String adminEmail, String action, String entityName, UUID entityId, String details);
}
