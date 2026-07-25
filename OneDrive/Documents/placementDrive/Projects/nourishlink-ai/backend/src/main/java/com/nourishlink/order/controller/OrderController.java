package com.nourishlink.order.controller;

import com.nourishlink.common.dto.ApiResponse;
import com.nourishlink.order.dto.ClaimFoodRequest;
import com.nourishlink.order.dto.OrderDto;
import com.nourishlink.order.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/claim")
    @PreAuthorize("hasAuthority('ROLE_NGO') or hasAuthority('NGO')")
    public ResponseEntity<ApiResponse<OrderDto>> claimFood(
            Principal principal,
            @Valid @RequestBody ClaimFoodRequest request) {
        OrderDto order = orderService.claimFoodItem(principal.getName(), request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Food batch claimed successfully", order));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderDto>> getOrderById(@PathVariable UUID id) {
        OrderDto order = orderService.getOrderById(id);
        return ResponseEntity.ok(ApiResponse.success(order));
    }

    @GetMapping("/ngo-my-claims")
    @PreAuthorize("hasAuthority('ROLE_NGO') or hasAuthority('NGO')")
    public ResponseEntity<ApiResponse<Page<OrderDto>>> getMyClaims(
            Principal principal,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<OrderDto> claims = orderService.getNgoOrders(principal.getName(), pageable);
        return ResponseEntity.ok(ApiResponse.success(claims));
    }

    @GetMapping("/restaurant-orders")
    @PreAuthorize("hasAuthority('ROLE_RESTAURANT_OWNER') or hasAuthority('RESTAURANT_OWNER')")
    public ResponseEntity<ApiResponse<Page<OrderDto>>> getRestaurantOrders(
            Principal principal,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<OrderDto> orders = orderService.getRestaurantOrders(principal.getName(), pageable);
        return ResponseEntity.ok(ApiResponse.success(orders));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<OrderDto>> updateOrderStatus(
            @PathVariable UUID id,
            @RequestParam String status) {
        OrderDto updated = orderService.updateOrderStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success("Order status updated to " + status, updated));
    }
}
