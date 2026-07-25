package com.nourishlink.ngo.service;

import com.nourishlink.common.exception.ResourceNotFoundException;
import com.nourishlink.ngo.dto.CreateNgoRequest;
import com.nourishlink.ngo.dto.NgoResponse;
import com.nourishlink.ngo.entity.Ngo;
import com.nourishlink.ngo.repository.NgoRepository;
import com.nourishlink.user.entity.User;
import com.nourishlink.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class NgoServiceImpl implements NgoService {

    private final NgoRepository ngoRepository;
    private final UserRepository userRepository;

    public NgoServiceImpl(NgoRepository ngoRepository, UserRepository userRepository) {
        this.ngoRepository = ngoRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public NgoResponse registerNgo(String userEmail, CreateNgoRequest request) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + userEmail));

        if (ngoRepository.existsByNgoRegistrationNumber(request.getNgoRegistrationNumber())) {
            throw new IllegalArgumentException("NGO with registration number " + request.getNgoRegistrationNumber() + " already exists.");
        }

        Ngo ngo = Ngo.builder()
                .user(user)
                .organizationName(request.getOrganizationName())
                .ngoRegistrationNumber(request.getNgoRegistrationNumber())
                .capacityPeople(request.getCapacityPeople())
                .address(request.getAddress())
                .city(request.getCity())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .isVerified(true) // Auto-verify for trusted registration flow
                .build();

        Ngo saved = ngoRepository.save(ngo);
        return mapToResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public NgoResponse getNgoProfile(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + userEmail));
        Ngo ngo = ngoRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("NGO profile not registered for user: " + userEmail));
        return mapToResponse(ngo);
    }

    @Override
    @Transactional(readOnly = true)
    public NgoResponse getNgoById(UUID id) {
        Ngo ngo = ngoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("NGO not found with ID: " + id));
        return mapToResponse(ngo);
    }

    @Override
    @Transactional
    public NgoResponse verifyNgo(UUID id) {
        Ngo ngo = ngoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("NGO not found with ID: " + id));
        ngo.setVerified(true);
        return mapToResponse(ngoRepository.save(ngo));
    }

    @Override
    @Transactional(readOnly = true)
    public List<NgoResponse> getAllNgos() {
        return ngoRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private NgoResponse mapToResponse(Ngo ngo) {
        return NgoResponse.builder()
                .id(ngo.getId())
                .userId(ngo.getUser().getId())
                .organizationName(ngo.getOrganizationName())
                .ngoRegistrationNumber(ngo.getNgoRegistrationNumber())
                .capacityPeople(ngo.getCapacityPeople())
                .address(ngo.getAddress())
                .city(ngo.getCity())
                .latitude(ngo.getLatitude())
                .longitude(ngo.getLongitude())
                .isVerified(ngo.isVerified())
                .createdAt(ngo.getCreatedAt())
                .build();
    }
}
