package com.nourishlink.delivery.service;

import com.nourishlink.common.exception.ResourceNotFoundException;
import com.nourishlink.delivery.dto.DeliveryAssignmentDto;
import com.nourishlink.delivery.dto.DeliveryPartnerDto;
import com.nourishlink.delivery.dto.LocationUpdateRequest;
import com.nourishlink.delivery.dto.RegisterDeliveryPartnerRequest;
import com.nourishlink.delivery.entity.DeliveryAssignment;
import com.nourishlink.delivery.entity.DeliveryPartner;
import com.nourishlink.delivery.repository.DeliveryAssignmentRepository;
import com.nourishlink.delivery.repository.DeliveryPartnerRepository;
import com.nourishlink.order.entity.Order;
import com.nourishlink.order.repository.OrderRepository;
import com.nourishlink.restaurant.entity.Restaurant;
import com.nourishlink.user.entity.User;
import com.nourishlink.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DeliveryServiceImpl implements DeliveryService {

    private final DeliveryPartnerRepository deliveryPartnerRepository;
    private final DeliveryAssignmentRepository deliveryAssignmentRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public DeliveryServiceImpl(
            DeliveryPartnerRepository deliveryPartnerRepository,
            DeliveryAssignmentRepository deliveryAssignmentRepository,
            UserRepository userRepository,
            OrderRepository orderRepository) {
        this.deliveryPartnerRepository = deliveryPartnerRepository;
        this.deliveryAssignmentRepository = deliveryAssignmentRepository;
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    @Transactional
    public DeliveryPartnerDto registerPartner(String userEmail, RegisterDeliveryPartnerRequest request) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + userEmail));

        DeliveryPartner partner = deliveryPartnerRepository.findByUserId(user.getId())
                .orElseGet(() -> DeliveryPartner.builder().user(user).build());

        partner.setVehicleType(request.getVehicleType());
        partner.setVehicleNumber(request.getVehicleNumber());
        partner.setDrivingLicenseNumber(request.getDrivingLicenseNumber());
        partner.setIsAvailable(true);
        if (request.getInitialLatitude() != null && request.getInitialLongitude() != null) {
            partner.setCurrentLatitude(request.getInitialLatitude());
            partner.setCurrentLongitude(request.getInitialLongitude());
            partner.setLastLocationUpdate(ZonedDateTime.now());
        }

        DeliveryPartner saved = deliveryPartnerRepository.save(partner);
        return mapPartnerToDto(saved);
    }

    @Override
    @Transactional
    public DeliveryPartnerDto updateLocation(String userEmail, LocationUpdateRequest request) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + userEmail));

        DeliveryPartner partner = deliveryPartnerRepository.findFirstByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Delivery partner profile not found for user: " + userEmail));

        partner.setCurrentLatitude(request.getLatitude());
        partner.setCurrentLongitude(request.getLongitude());
        partner.setLastLocationUpdate(ZonedDateTime.now());

        DeliveryPartner updated = deliveryPartnerRepository.save(partner);
        return mapPartnerToDto(updated);
    }

    @Override
    @Transactional
    public DeliveryAssignmentDto dispatchOrder(UUID orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + orderId));

        Restaurant restaurant = order.getRestaurant();
        double rLat = restaurant.getLatitude() != null ? restaurant.getLatitude() : 0.0;
        double rLng = restaurant.getLongitude() != null ? restaurant.getLongitude() : 0.0;

        List<DeliveryPartner> availablePartners = deliveryPartnerRepository.findByIsAvailableTrue();

        if (availablePartners.isEmpty()) {
            throw new IllegalStateException("No available delivery partners near pickup location");
        }

        // Find closest available delivery partner via Haversine distance
        DeliveryPartner optimalPartner = availablePartners.stream()
                .filter(p -> p.getCurrentLatitude() != null && p.getCurrentLongitude() != null)
                .min(Comparator.comparingDouble(p -> haversineDistance(rLat, rLng, p.getCurrentLatitude(), p.getCurrentLongitude())))
                .orElse(availablePartners.get(0));

        DeliveryAssignment assignment = DeliveryAssignment.builder()
                .order(order)
                .deliveryPartner(optimalPartner)
                .status("ASSIGNED")
                .assignedAt(ZonedDateTime.now())
                .build();

        DeliveryAssignment saved = deliveryAssignmentRepository.save(assignment);
        order.setDeliveryPartner(optimalPartner);
        order.setOrderStatus("CONFIRMED");
        orderRepository.save(order);

        return mapAssignmentToDto(saved);
    }

    @Override
    @Transactional
    public DeliveryAssignmentDto updateAssignmentStatus(UUID assignmentId, String status) {
        DeliveryAssignment assignment = deliveryAssignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Delivery assignment not found with ID: " + assignmentId));

        assignment.setStatus(status.toUpperCase());
        if ("PICKED_UP".equalsIgnoreCase(status)) {
            assignment.setPickedUpAt(ZonedDateTime.now());
            assignment.getOrder().setOrderStatus("IN_TRANSIT");
        } else if ("COMPLETED".equalsIgnoreCase(status) || "DELIVERED".equalsIgnoreCase(status)) {
            assignment.setDeliveredAt(ZonedDateTime.now());
            assignment.getOrder().setOrderStatus("DELIVERED");
        }
        orderRepository.save(assignment.getOrder());
        DeliveryAssignment updated = deliveryAssignmentRepository.save(assignment);

        return mapAssignmentToDto(updated);
    }

    @Override
    public List<DeliveryAssignmentDto> getPartnerAssignments(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + userEmail));

        DeliveryPartner partner = deliveryPartnerRepository.findFirstByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Delivery partner profile not found for user: " + userEmail));

        List<DeliveryAssignment> assignments = deliveryAssignmentRepository.findByDeliveryPartnerId(partner.getId());
        return assignments.stream().map(this::mapAssignmentToDto).collect(Collectors.toList());
    }

    private double haversineDistance(double lat1, double lon1, double lat2, double lon2) {
        double r = 6371.0; // Radius of the Earth in km
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return r * c;
    }

    private DeliveryPartnerDto mapPartnerToDto(DeliveryPartner p) {
        return DeliveryPartnerDto.builder()
                .id(p.getId())
                .userId(p.getUser().getId())
                .fullName(p.getUser().getFullName())
                .phoneNumber(p.getUser().getPhoneNumber())
                .vehicleType(p.getVehicleType())
                .vehicleNumber(p.getVehicleNumber())
                .drivingLicenseNumber(p.getDrivingLicenseNumber())
                .isAvailable(p.getIsAvailable())
                .currentLatitude(p.getCurrentLatitude())
                .currentLongitude(p.getCurrentLongitude())
                .lastLocationUpdate(p.getLastLocationUpdate())
                .rating(p.getRating())
                .createdAt(p.getCreatedAt())
                .build();
    }

    private DeliveryAssignmentDto mapAssignmentToDto(DeliveryAssignment a) {
        Order o = a.getOrder();
        return DeliveryAssignmentDto.builder()
                .id(a.getId())
                .orderId(o.getId())
                .foodItemId(o.getFoodItem().getId())
                .foodTitle(o.getFoodItem().getTitle())
                .restaurantName(o.getRestaurant().getName())
                .restaurantAddress(o.getRestaurant().getAddress())
                .ngoName(o.getNgo().getOrganizationName())
                .ngoAddress(o.getNgo().getAddress())
                .deliveryPartnerId(a.getDeliveryPartner().getId())
                .deliveryPartnerName(a.getDeliveryPartner().getUser().getFullName())
                .status(a.getStatus())
                .pickupVerificationQr(o.getPickupVerificationQr())
                .deliveryVerificationQr(o.getDeliveryVerificationQr())
                .assignedAt(a.getAssignedAt())
                .pickedUpAt(a.getPickedUpAt())
                .deliveredAt(a.getDeliveredAt())
                .build();
    }
}
