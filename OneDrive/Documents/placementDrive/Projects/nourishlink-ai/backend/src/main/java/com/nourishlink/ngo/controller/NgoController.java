package com.nourishlink.ngo.controller;

import com.nourishlink.common.dto.ApiResponse;
import com.nourishlink.ngo.dto.CreateNgoRequest;
import com.nourishlink.ngo.dto.NgoResponse;
import com.nourishlink.ngo.service.NgoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/ngos")
public class NgoController {

    private final NgoService ngoService;

    public NgoController(NgoService ngoService) {
        this.ngoService = ngoService;
    }

    @PostMapping("/register")
    @PreAuthorize("hasAuthority('ROLE_NGO') or hasAuthority('NGO')")
    public ResponseEntity<ApiResponse<NgoResponse>> registerNgo(
            Principal principal,
            @Valid @RequestBody CreateNgoRequest request) {
        NgoResponse response = ngoService.registerNgo(principal.getName(), request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("NGO profile registered successfully", response));
    }

    @GetMapping("/me")
    @PreAuthorize("hasAuthority('ROLE_NGO') or hasAuthority('NGO')")
    public ResponseEntity<ApiResponse<NgoResponse>> getMyProfile(Principal principal) {
        NgoResponse response = ngoService.getNgoProfile(principal.getName());
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<NgoResponse>> getNgoById(@PathVariable UUID id) {
        NgoResponse response = ngoService.getNgoById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_SUPER_ADMIN') or hasAuthority('SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<List<NgoResponse>>> getAllNgos() {
        List<NgoResponse> response = ngoService.getAllNgos();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PatchMapping("/{id}/verify")
    @PreAuthorize("hasAuthority('ROLE_SUPER_ADMIN') or hasAuthority('SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<NgoResponse>> verifyNgo(@PathVariable UUID id) {
        NgoResponse response = ngoService.verifyNgo(id);
        return ResponseEntity.ok(ApiResponse.success("NGO verified successfully", response));
    }
}
