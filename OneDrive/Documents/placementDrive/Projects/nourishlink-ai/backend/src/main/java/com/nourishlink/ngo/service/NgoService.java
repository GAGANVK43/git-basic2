package com.nourishlink.ngo.service;

import com.nourishlink.ngo.dto.CreateNgoRequest;
import com.nourishlink.ngo.dto.NgoResponse;

import java.util.List;
import java.util.UUID;

public interface NgoService {
    NgoResponse registerNgo(String userEmail, CreateNgoRequest request);
    NgoResponse getNgoProfile(String userEmail);
    NgoResponse getNgoById(UUID id);
    NgoResponse verifyNgo(UUID id);
    List<NgoResponse> getAllNgos();
}
