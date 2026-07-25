package com.nourishlink.delivery.service;

import com.nourishlink.delivery.dto.DeliveryAssignmentDto;
import com.nourishlink.delivery.dto.DeliveryPartnerDto;
import com.nourishlink.delivery.dto.LocationUpdateRequest;
import com.nourishlink.delivery.dto.RegisterDeliveryPartnerRequest;

import java.util.List;
import java.util.UUID;

public interface DeliveryService {
    DeliveryPartnerDto registerPartner(String userEmail, RegisterDeliveryPartnerRequest request);
    DeliveryPartnerDto updateLocation(String userEmail, LocationUpdateRequest request);
    DeliveryAssignmentDto dispatchOrder(UUID orderId);
    DeliveryAssignmentDto updateAssignmentStatus(UUID assignmentId, String status);
    List<DeliveryAssignmentDto> getPartnerAssignments(String userEmail);
}
