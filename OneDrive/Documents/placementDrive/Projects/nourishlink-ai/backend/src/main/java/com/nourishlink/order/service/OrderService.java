package com.nourishlink.order.service;

import com.nourishlink.order.dto.ClaimFoodRequest;
import com.nourishlink.order.dto.OrderDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface OrderService {
    OrderDto claimFoodItem(String ngoEmail, ClaimFoodRequest request);
    OrderDto getOrderById(UUID id);
    Page<OrderDto> getNgoOrders(String ngoEmail, Pageable pageable);
    Page<OrderDto> getRestaurantOrders(String restaurantEmail, Pageable pageable);
    OrderDto updateOrderStatus(UUID orderId, String newStatus);
}
