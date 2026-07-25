package com.nourishlink.sponsor.controller;

import com.nourishlink.common.dto.ApiResponse;
import com.nourishlink.sponsor.dto.CreateSponsorRequest;
import com.nourishlink.sponsor.dto.SponsorDto;
import com.nourishlink.sponsor.service.SponsorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/sponsors")
public class SponsorController {

    private final SponsorService sponsorService;

    public SponsorController(SponsorService sponsorService) {
        this.sponsorService = sponsorService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<SponsorDto>> registerSponsor(
            Principal principal,
            @Valid @RequestBody CreateSponsorRequest request) {
        SponsorDto sponsor = sponsorService.registerSponsor(principal.getName(), request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Sponsor registered successfully", sponsor));
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<SponsorDto>> getMyProfile(Principal principal) {
        SponsorDto sponsor = sponsorService.getSponsorProfile(principal.getName());
        return ResponseEntity.ok(ApiResponse.success(sponsor));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SponsorDto>> getSponsorById(@PathVariable UUID id) {
        SponsorDto sponsor = sponsorService.getSponsorById(id);
        return ResponseEntity.ok(ApiResponse.success(sponsor));
    }

    @GetMapping("/leaderboard")
    public ResponseEntity<ApiResponse<List<SponsorDto>>> getLeaderboard() {
        List<SponsorDto> leaderboard = sponsorService.getLeaderboard();
        return ResponseEntity.ok(ApiResponse.success(leaderboard));
    }
}
