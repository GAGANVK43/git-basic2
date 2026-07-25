package com.nourishlink.delivery.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nourishlink.delivery.dto.LocationUpdateRequest;
import com.nourishlink.delivery.dto.RegisterDeliveryPartnerRequest;
import com.nourishlink.delivery.entity.DeliveryPartner;
import com.nourishlink.delivery.repository.DeliveryPartnerRepository;
import com.nourishlink.food.entity.FoodItem;
import com.nourishlink.food.repository.FoodItemRepository;
import com.nourishlink.ngo.entity.Ngo;
import com.nourishlink.ngo.repository.NgoRepository;
import com.nourishlink.order.entity.Order;
import com.nourishlink.order.repository.OrderRepository;
import com.nourishlink.restaurant.entity.Restaurant;
import com.nourishlink.restaurant.repository.RestaurantRepository;
import com.nourishlink.security.JwtTokenProvider;
import com.nourishlink.user.entity.Role;
import com.nourishlink.user.entity.User;
import com.nourishlink.user.repository.RoleRepository;
import com.nourishlink.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Set;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class DeliveryControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private DeliveryPartnerRepository deliveryPartnerRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private NgoRepository ngoRepository;

    @Autowired
    private FoodItemRepository foodItemRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private ObjectMapper objectMapper;

    private String driverToken;
    private User driverUser;

    @BeforeEach
    void setUp() {
        Role driverRole = roleRepository.save(Role.builder().name("ROLE_VOLUNTEER").description("Volunteer Driver").build());
        Role ngoRole = roleRepository.save(Role.builder().name("ROLE_NGO").description("NGO Role").build());

        driverUser = userRepository.save(User.builder()
                .fullName("Siddharth Driver")
                .email("siddharth@delivery.com")
                .phoneNumber("+919876599999")
                .passwordHash("hashedpass")
                .roles(Set.of(driverRole))
                .isActive(true)
                .build());

        User ngoUser = userRepository.save(User.builder()
                .fullName("Feeding India Admin")
                .email("contact@feedingindia.org")
                .phoneNumber("+919876588888")
                .passwordHash("hashedpass")
                .roles(Set.of(ngoRole))
                .isActive(true)
                .build());

        User restOwner = userRepository.save(User.builder()
                .fullName("Chef Sanjeev")
                .email("sanjeev@yellowchilli.com")
                .phoneNumber("+919876577777")
                .passwordHash("hashedpass")
                .isActive(true)
                .build());

        Restaurant restaurant = restaurantRepository.save(Restaurant.builder()
                .owner(restOwner)
                .name("Yellow Chilli")
                .address("Powai, Mumbai")
                .city("Mumbai")
                .state("Maharashtra")
                .pincode("400076")
                .latitude(19.1176)
                .longitude(72.9060)
                .contactPhone("+919876577777")
                .fssaiLicense("11521001000999")
                .build());

        Ngo ngo = ngoRepository.save(Ngo.builder()
                .user(ngoUser)
                .organizationName("Feeding India")
                .ngoRegistrationNumber("NGO-FI-888")
                .address("Powai, Mumbai")
                .city("Mumbai")
                .latitude(19.1176)
                .longitude(72.9060)
                .capacityPeople(300)
                .build());

        FoodItem foodItem = foodItemRepository.save(FoodItem.builder()
                .restaurant(restaurant)
                .title("Mix Veg Curry & Rice")
                .category("CURRY")
                .quantityKg(12.0)
                .servingsCount(30)
                .preparedTime(ZonedDateTime.now())
                .expiryTime(ZonedDateTime.now().plusHours(6))
                .status("RESERVED")
                .build());

        orderRepository.save(Order.builder()
                .foodItem(foodItem)
                .ngo(ngo)
                .restaurant(restaurant)
                .orderStatus("RESERVED")
                .pickupVerificationQr("QR-PK-9999")
                .deliveryVerificationQr("QR-DL-9999")
                .build());

        driverToken = jwtTokenProvider.generateAccessToken(driverUser.getEmail(), List.of("ROLE_VOLUNTEER"));
    }

    @Test
    @DisplayName("POST /api/v1/delivery/partners/register - Success")
    void registerPartner_Success() throws Exception {
        RegisterDeliveryPartnerRequest req = new RegisterDeliveryPartnerRequest();
        req.setVehicleType("MOTORCYCLE");
        req.setVehicleNumber("MH02EF5678");
        req.setDrivingLicenseNumber("DL-99999-MH");
        req.setInitialLatitude(19.1170);
        req.setInitialLongitude(72.9050);

        mockMvc.perform(post("/api/v1/delivery/partners/register")
                        .header("Authorization", "Bearer " + driverToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.vehicleType").value("MOTORCYCLE"));
    }

    @Test
    @DisplayName("PATCH /api/v1/delivery/partners/location - Success")
    void updateLocation_Success() throws Exception {
        deliveryPartnerRepository.save(DeliveryPartner.builder()
                .user(driverUser)
                .vehicleType("BICYCLE")
                .isAvailable(true)
                .build());

        LocationUpdateRequest req = new LocationUpdateRequest(19.1200, 72.9100);

        mockMvc.perform(patch("/api/v1/delivery/partners/location")
                        .header("Authorization", "Bearer " + driverToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.currentLatitude").value(19.1200));
    }
}
