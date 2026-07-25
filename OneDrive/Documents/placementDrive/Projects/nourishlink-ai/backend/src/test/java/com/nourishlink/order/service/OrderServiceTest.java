package com.nourishlink.order.service;

import com.nourishlink.food.entity.FoodItem;
import com.nourishlink.food.repository.FoodItemRepository;
import com.nourishlink.ngo.entity.Ngo;
import com.nourishlink.ngo.repository.NgoRepository;
import com.nourishlink.order.dto.ClaimFoodRequest;
import com.nourishlink.order.dto.OrderDto;
import com.nourishlink.order.entity.Order;
import com.nourishlink.order.repository.OrderRepository;
import com.nourishlink.restaurant.entity.Restaurant;
import com.nourishlink.user.entity.User;
import com.nourishlink.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.ZonedDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private FoodItemRepository foodItemRepository;

    @Mock
    private NgoRepository ngoRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private OrderServiceImpl orderService;

    private User ngoUser;
    private Ngo ngo;
    private Restaurant restaurant;
    private FoodItem foodItem;

    @BeforeEach
    void setUp() {
        ngoUser = User.builder()
                .email("contact@hopefoundation.org")
                .fullName("Hope Shelter Admin")
                .phoneNumber("+919888877777")
                .isActive(true)
                .build();

        ngo = Ngo.builder()
                .user(ngoUser)
                .organizationName("Hope Foundation")
                .ngoRegistrationNumber("NGO-MH-2024-001")
                .capacityPeople(200)
                .address("Andheri East, Mumbai")
                .city("Mumbai")
                .latitude(19.1197)
                .longitude(72.8464)
                .isVerified(true)
                .build();

        restaurant = Restaurant.builder()
                .name("Taj Grand")
                .address("Colaba, Mumbai")
                .city("Mumbai")
                .build();

        foodItem = FoodItem.builder()
                .restaurant(restaurant)
                .title("Dal Makhani & Roti")
                .category("CURRY")
                .quantityKg(15.0)
                .servingsCount(38)
                .preparedTime(ZonedDateTime.now())
                .expiryTime(ZonedDateTime.now().plusHours(6))
                .status("AVAILABLE")
                .build();
    }

    @Test
    @DisplayName("Should claim food item successfully when available and NGO verified")
    void claimFoodItem_Success() {
        UUID foodItemId = UUID.randomUUID();
        ClaimFoodRequest request = new ClaimFoodRequest();
        request.setFoodItemId(foodItemId);

        when(userRepository.findByEmail(ngoUser.getEmail())).thenReturn(Optional.of(ngoUser));
        when(ngoRepository.findByUserId(ngoUser.getId())).thenReturn(Optional.of(ngo));
        when(foodItemRepository.findById(foodItemId)).thenReturn(Optional.of(foodItem));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        OrderDto result = orderService.claimFoodItem(ngoUser.getEmail(), request);

        assertNotNull(result);
        assertEquals("RESERVED", result.getOrderStatus());
        assertEquals("Dal Makhani & Roti", result.getFoodTitle());
        assertEquals("Hope Foundation", result.getNgoName());
        assertEquals("RESERVED", foodItem.getStatus());

        verify(foodItemRepository, times(1)).save(foodItem);
        verify(orderRepository, times(1)).save(any(Order.class));
    }

    @Test
    @DisplayName("Should throw IllegalStateException when food item is already reserved")
    void claimFoodItem_AlreadyReserved_ThrowsException() {
        UUID foodItemId = UUID.randomUUID();
        foodItem.setStatus("RESERVED");

        ClaimFoodRequest request = new ClaimFoodRequest();
        request.setFoodItemId(foodItemId);

        when(userRepository.findByEmail(ngoUser.getEmail())).thenReturn(Optional.of(ngoUser));
        when(ngoRepository.findByUserId(ngoUser.getId())).thenReturn(Optional.of(ngo));
        when(foodItemRepository.findById(foodItemId)).thenReturn(Optional.of(foodItem));

        assertThrows(IllegalStateException.class, () -> orderService.claimFoodItem(ngoUser.getEmail(), request));
        verify(orderRepository, never()).save(any());
    }
}
