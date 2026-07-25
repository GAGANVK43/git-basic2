package com.nourishlink.admin.service;

import com.nourishlink.admin.dto.AuditLogDto;
import com.nourishlink.admin.dto.UserAdminStatusRequestDto;
import com.nourishlink.admin.entity.AuditLog;
import com.nourishlink.admin.repository.AuditLogRepository;
import com.nourishlink.common.exception.ResourceNotFoundException;
import com.nourishlink.ngo.entity.Ngo;
import com.nourishlink.ngo.repository.NgoRepository;
import com.nourishlink.restaurant.entity.Restaurant;
import com.nourishlink.restaurant.repository.RestaurantRepository;
import com.nourishlink.user.entity.User;
import com.nourishlink.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AdminServiceImpl implements AdminService {

    private final AuditLogRepository auditLogRepository;
    private final RestaurantRepository restaurantRepository;
    private final NgoRepository ngoRepository;
    private final UserRepository userRepository;

    public AdminServiceImpl(
            AuditLogRepository auditLogRepository,
            RestaurantRepository restaurantRepository,
            NgoRepository ngoRepository,
            UserRepository userRepository) {
        this.auditLogRepository = auditLogRepository;
        this.restaurantRepository = restaurantRepository;
        this.ngoRepository = ngoRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public void verifyRestaurant(UUID restaurantId, String adminEmail) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with ID: " + restaurantId));

        restaurant.setVerified(true);
        restaurantRepository.save(restaurant);

        logAction(adminEmail, "VERIFY_RESTAURANT", "Restaurant", restaurantId, "FSSAI License verified for: " + restaurant.getName());
    }

    @Override
    @Transactional
    public void verifyNgo(UUID ngoId, String adminEmail) {
        Ngo ngo = ngoRepository.findById(ngoId)
                .orElseThrow(() -> new ResourceNotFoundException("NGO not found with ID: " + ngoId));

        ngo.setVerified(true);
        ngoRepository.save(ngo);

        logAction(adminEmail, "VERIFY_NGO", "Ngo", ngoId, "NGO Registration verified for: " + ngo.getOrganizationName());
    }

    @Override
    @Transactional
    public void updateUserStatus(UUID userId, UserAdminStatusRequestDto request, String adminEmail) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

        user.setActive(request.getIsActive());
        userRepository.save(user);

        logAction(adminEmail, "UPDATE_USER_STATUS", "User", userId, "Updated user active status to: " + request.getIsActive());
    }

    @Override
    public List<AuditLogDto> getAuditLogs() {
        return auditLogRepository.findTop50ByOrderByTimestampDesc().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void logAction(String adminEmail, String action, String entityName, UUID entityId, String details) {
        User actor = userRepository.findByEmail(adminEmail).orElse(null);

        AuditLog log = AuditLog.builder()
                .actorId(actor != null ? actor.getId() : null)
                .actorEmail(adminEmail != null ? adminEmail : "SYSTEM")
                .action(action)
                .entityName(entityName)
                .entityId(entityId)
                .details(details)
                .ipAddress("127.0.0.1")
                .build();

        auditLogRepository.save(log);
    }

    private AuditLogDto mapToDto(AuditLog l) {
        return AuditLogDto.builder()
                .id(l.getId())
                .actorId(l.getActorId())
                .actorEmail(l.getActorEmail())
                .action(l.getAction())
                .entityName(l.getEntityName())
                .entityId(l.getEntityId())
                .details(l.getDetails())
                .ipAddress(l.getIpAddress())
                .timestamp(l.getTimestamp())
                .build();
    }
}
