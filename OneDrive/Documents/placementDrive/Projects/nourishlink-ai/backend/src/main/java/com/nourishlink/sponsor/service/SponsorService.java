package com.nourishlink.sponsor.service;

import com.nourishlink.sponsor.dto.CreateSponsorRequest;
import com.nourishlink.sponsor.dto.SponsorDto;

import java.util.List;
import java.util.UUID;

public interface SponsorService {
    SponsorDto registerSponsor(String userEmail, CreateSponsorRequest request);
    SponsorDto getSponsorProfile(String userEmail);
    SponsorDto getSponsorById(UUID id);
    List<SponsorDto> getLeaderboard();
}
