package com.nourishlink.delivery.service;

import com.nourishlink.delivery.dto.DeliveryAssignmentDto;
import com.nourishlink.delivery.dto.DeliveryPartnerDto;
import com.nourishlink.delivery.dto.LocationUpdateRequest;
import com.nourishlink.delivery.dto.RegisterDeliveryPartnerRequest;
import com.nourishlink.delivery.entity.DeliveryAssignment;
import com.nourishlink.delivery.entity.DeliveryPartner;
import com.nourishlink.delivery.repository.DeliveryAssignmentRepository;
import com.nourishlink.delivery.repository.DeliveryPartnerRepository;
import com.nourishlink.food.entity.FoodItem;
import com.nourishlink.ngo.entity.Ngo;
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

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeliveryServiceTest {

    @Mock
    private DeliveryPartnerRepository deliveryPartnerRepository;

    @Mock
    private DeliveryAssignmentRepository deliveryAssignmentRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private DeliveryServiceImpl deliveryService;

    private User driverUser;
    private DeliveryPartner partner;
    private Order order;

    @BeforeEach
    void setUp() {
        driverUser = User.builder()
                .fullName("Rohan Volunteer")
                .email("rohan@volunteer.org")
                .phoneNumber("+919876543210")
                .build();
        driverUser.setId(UUID.randomUUID());

        partner = DeliveryPartner.builder()
                .id(UUID.randomUUID())
                .user(driverUser)
                .vehicleType("MOTORCYCLE")
                .isAvailable(true)
                .currentLatitude(19.0760)
                .currentLongitude(72.8777)
                .build();

        Restaurant restaurant = Restaurant.builder()
                .name("Taj Palace")
                .address("Colaba")
                .latitude(19.0700)
                .longitude(72.8700)
                .build();
        restaurant.setId(UUID.randomUUID());

        Ngo ngo = Ngo.builder()
                .organizationName("Robin Hood Army")
                .address("Bandra")
                .build();
        ngo.setId(UUID.randomUUID());

        FoodItem foodItem = FoodItem.builder()
                .title("Dal Makhani & Naan")
                .build();
        foodItem.setId(UUID.randomUUID());

        order = Order.builder()
                .restaurant(restaurant)
                .ngo(ngo)
                .foodItem(foodItem)
                .orderStatus("RESERVED")
                .build();
        order.setId(UUID.randomUUID());
    }

    @Test
    @DisplayName("registerPartner - Success")
    void registerPartner_Success() {
        RegisterDeliveryPartnerRequest request = new RegisterDeliveryPartnerRequest();
        request.setVehicleType("BICYCLE");
        request.setVehicleNumber("MH01AB1234");

        when(userRepository.findByEmail(driverUser.getEmail())).thenReturn(Optional.of(driverUser));
        when(deliveryPartnerRepository.findByUserId(driverUser.getId())).thenReturn(Optional.empty());
        when(deliveryPartnerRepository.save(any(DeliveryPartner.class))).thenReturn(partner);

        DeliveryPartnerDto result = deliveryService.registerPartner(driverUser.getEmail(), request);

        assertThat(result).isNotNull();
        verify(deliveryPartnerRepository, times(1)).save(any(DeliveryPartner.class));
    }

    @Test
    @DisplayName("dispatchOrder - AI Nearest Partner Matching Success")
    void dispatchOrder_Success() {
        when(orderRepository.findById(order.getId())).thenReturn(Optional.of(order));
        when(deliveryPartnerRepository.findByIsAvailableTrue()).thenReturn(List.of(partner));
        when(deliveryAssignmentRepository.save(any(DeliveryAssignment.class))).thenAnswer(i -> {
            DeliveryAssignment a = i.getArgument(0);
            a.setId(UUID.randomUUID());
            return a;
        });

        DeliveryAssignmentDto dto = deliveryService.dispatchOrder(order.getId());

        assertThat(dto).isNotNull();
        assertThat(dto.getDeliveryPartnerName()).isEqualTo("Rohan Volunteer");
        assertThat(dto.getStatus()).isEqualTo("ASSIGNED");
    }

    @Test
    @DisplayName("updateLocation - Updates Lat/Lng")
    void updateLocation_Success() {
        LocationUpdateRequest req = new LocationUpdateRequest(19.0800, 72.8800);
        when(userRepository.findByEmail(driverUser.getEmail())).thenReturn(Optional.of(driverUser));
        when(deliveryPartnerRepository.findFirstByUserId(driverUser.getId())).thenReturn(Optional.of(partner));
        when(deliveryPartnerRepository.save(any(DeliveryPartner.class))).thenReturn(partner);

        DeliveryPartnerDto updated = deliveryService.updateLocation(driverUser.getEmail(), req);

        assertThat(updated).isNotNull();
        verify(deliveryPartnerRepository, times(1)).save(partner);
    }
}
