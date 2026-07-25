package com.nourishlink.delivery.controller;

import com.nourishlink.common.dto.ApiResponse;
import com.nourishlink.delivery.dto.DeliveryAssignmentDto;
import com.nourishlink.delivery.dto.DeliveryPartnerDto;
import com.nourishlink.delivery.dto.LocationUpdateRequest;
import com.nourishlink.delivery.dto.RegisterDeliveryPartnerRequest;
import com.nourishlink.delivery.service.DeliveryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/delivery")
public class DeliveryController {

    private final DeliveryService deliveryService;

    public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @PostMapping("/partners/register")
    public ResponseEntity<ApiResponse<DeliveryPartnerDto>> registerPartner(
            Principal principal,
            @Valid @RequestBody RegisterDeliveryPartnerRequest request) {
        DeliveryPartnerDto partner = deliveryService.registerPartner(principal.getName(), request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Delivery partner registered successfully", partner));
    }

    @PatchMapping("/partners/location")
    public ResponseEntity<ApiResponse<DeliveryPartnerDto>> updateLocation(
            Principal principal,
            @Valid @RequestBody LocationUpdateRequest request) {
        DeliveryPartnerDto updated = deliveryService.updateLocation(principal.getName(), request);
        return ResponseEntity.ok(ApiResponse.success("Location updated successfully", updated));
    }

    @PostMapping("/assignments/dispatch/{orderId}")
    @PreAuthorize("hasAuthority('ROLE_NGO') or hasAuthority('NGO') or hasAuthority('ROLE_SUPER_ADMIN') or hasAuthority('SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<DeliveryAssignmentDto>> dispatchOrder(@PathVariable UUID orderId) {
        DeliveryAssignmentDto assignment = deliveryService.dispatchOrder(orderId);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Order dispatched to delivery partner", assignment));
    }

    @PatchMapping("/assignments/{id}/status")
    public ResponseEntity<ApiResponse<DeliveryAssignmentDto>> updateAssignmentStatus(
            @PathVariable UUID id,
            @RequestParam String status) {
        DeliveryAssignmentDto updated = deliveryService.updateAssignmentStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success("Assignment status updated to " + status, updated));
    }

    @GetMapping("/assignments/my-deliveries")
    public ResponseEntity<ApiResponse<List<DeliveryAssignmentDto>>> getMyDeliveries(Principal principal) {
        List<DeliveryAssignmentDto> list = deliveryService.getPartnerAssignments(principal.getName());
        return ResponseEntity.ok(ApiResponse.success(list));
    }
}
