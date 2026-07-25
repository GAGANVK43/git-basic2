package com.nourishlink.order.service;

import com.nourishlink.common.exception.ResourceNotFoundException;
import com.nourishlink.common.exception.UnauthorizedException;
import com.nourishlink.food.entity.FoodItem;
import com.nourishlink.food.repository.FoodItemRepository;
import com.nourishlink.ngo.entity.Ngo;
import com.nourishlink.ngo.repository.NgoRepository;
import com.nourishlink.order.dto.ClaimFoodRequest;
import com.nourishlink.order.dto.OrderDto;
import com.nourishlink.order.entity.Order;
import com.nourishlink.order.repository.OrderRepository;
import com.nourishlink.restaurant.entity.Restaurant;
import com.nourishlink.restaurant.repository.RestaurantRepository;
import com.nourishlink.user.entity.User;
import com.nourishlink.user.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final FoodItemRepository foodItemRepository;
    private final NgoRepository ngoRepository;
    private final RestaurantRepository restaurantRepository;
    private final UserRepository userRepository;

    public OrderServiceImpl(OrderRepository orderRepository,
                            FoodItemRepository foodItemRepository,
                            NgoRepository ngoRepository,
                            RestaurantRepository restaurantRepository,
                            UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.foodItemRepository = foodItemRepository;
        this.ngoRepository = ngoRepository;
        this.restaurantRepository = restaurantRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public OrderDto claimFoodItem(String ngoEmail, ClaimFoodRequest request) {
        User user = userRepository.findByEmail(ngoEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + ngoEmail));

        Ngo ngo = ngoRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("NGO profile not registered for user: " + ngoEmail));

        if (!ngo.isVerified()) {
            throw new UnauthorizedException("NGO registration verification pending.");
        }

        FoodItem foodItem = foodItemRepository.findById(request.getFoodItemId())
                .orElseThrow(() -> new ResourceNotFoundException("Food item not found with ID: " + request.getFoodItemId()));

        if (!"AVAILABLE".equalsIgnoreCase(foodItem.getStatus())) {
            throw new IllegalStateException("Food item is no longer available for claiming.");
        }

        if (foodItem.getExpiryTime().isBefore(ZonedDateTime.now())) {
            foodItem.setStatus("EXPIRED");
            foodItemRepository.save(foodItem);
            throw new IllegalStateException("Food item has expired.");
        }

        // Lock food item state
        foodItem.setStatus("RESERVED");
        foodItemRepository.save(foodItem);

        String pickupQr = "QR-PK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String deliveryQr = "QR-DL-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Order order = Order.builder()
                .foodItem(foodItem)
                .restaurant(foodItem.getRestaurant())
                .ngo(ngo)
                .orderStatus("RESERVED")
                .pickupVerificationQr(pickupQr)
                .deliveryVerificationQr(deliveryQr)
                .estimatedDeliveryTime(ZonedDateTime.now().plusHours(2))
                .build();

        Order savedOrder = orderRepository.save(order);
        return mapToDto(savedOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderDto getOrderById(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));
        return mapToDto(order);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<OrderDto> getNgoOrders(String ngoEmail, Pageable pageable) {
        User user = userRepository.findByEmail(ngoEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + ngoEmail));
        Ngo ngo = ngoRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("NGO profile not found"));

        return orderRepository.findByNgoId(ngo.getId(), pageable).map(this::mapToDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<OrderDto> getRestaurantOrders(String restaurantEmail, Pageable pageable) {
        User user = userRepository.findByEmail(restaurantEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + restaurantEmail));
        Restaurant restaurant = restaurantRepository.findFirstByOwnerId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant profile not found"));

        return orderRepository.findByRestaurantId(restaurant.getId(), pageable).map(this::mapToDto);
    }

    @Override
    @Transactional
    public OrderDto updateOrderStatus(UUID orderId, String newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + orderId));

        order.setOrderStatus(newStatus);
        if ("DELIVERED".equalsIgnoreCase(newStatus)) {
            order.setActualDeliveryTime(ZonedDateTime.now());
            order.getFoodItem().setStatus("DELIVERED");
            foodItemRepository.save(order.getFoodItem());
        }

        Order updated = orderRepository.save(order);
        return mapToDto(updated);
    }

    private OrderDto mapToDto(Order order) {
        return OrderDto.builder()
                .id(order.getId())
                .foodItemId(order.getFoodItem().getId())
                .foodTitle(order.getFoodItem().getTitle())
                .foodCategory(order.getFoodItem().getCategory())
                .quantityKg(order.getFoodItem().getQuantityKg())
                .estimatedServings(order.getFoodItem().getServingsCount())
                .restaurantId(order.getRestaurant().getId())
                .restaurantName(order.getRestaurant().getName())
                .restaurantAddress(order.getRestaurant().getAddress())
                .ngoId(order.getNgo().getId())
                .ngoName(order.getNgo().getOrganizationName())
                .orderStatus(order.getOrderStatus())
                .pickupVerificationQr(order.getPickupVerificationQr())
                .deliveryVerificationQr(order.getDeliveryVerificationQr())
                .estimatedDeliveryTime(order.getEstimatedDeliveryTime())
                .actualDeliveryTime(order.getActualDeliveryTime())
                .createdAt(order.getCreatedAt())
                .build();
    }
}
