package com.nourishlink.sponsor.service;

import com.nourishlink.common.exception.ResourceNotFoundException;
import com.nourishlink.sponsor.dto.CreateSponsorRequest;
import com.nourishlink.sponsor.dto.SponsorDto;
import com.nourishlink.sponsor.entity.Sponsor;
import com.nourishlink.sponsor.repository.SponsorRepository;
import com.nourishlink.user.entity.User;
import com.nourishlink.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class SponsorServiceImpl implements SponsorService {

    private final SponsorRepository sponsorRepository;
    private final UserRepository userRepository;

    public SponsorServiceImpl(SponsorRepository sponsorRepository, UserRepository userRepository) {
        this.sponsorRepository = sponsorRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public SponsorDto registerSponsor(String userEmail, CreateSponsorRequest request) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + userEmail));

        Sponsor sponsor = sponsorRepository.findByUserId(user.getId())
                .orElseGet(() -> Sponsor.builder().user(user).build());

        sponsor.setCompanyName(request.getCompanyName());
        sponsor.setCsrTaxId(request.getCsrTaxId());

        Sponsor saved = sponsorRepository.save(sponsor);
        return mapToDto(saved);
    }

    @Override
    public SponsorDto getSponsorProfile(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + userEmail));

        Sponsor sponsor = sponsorRepository.findFirstByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Sponsor profile not found for user: " + userEmail));

        return mapToDto(sponsor);
    }

    @Override
    public SponsorDto getSponsorById(UUID id) {
        Sponsor sponsor = sponsorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sponsor profile not found with ID: " + id));
        return mapToDto(sponsor);
    }

    @Override
    public List<SponsorDto> getLeaderboard() {
        return sponsorRepository.findTopSponsors().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private SponsorDto mapToDto(Sponsor s) {
        return SponsorDto.builder()
                .id(s.getId())
                .userId(s.getUser().getId())
                .fullName(s.getUser().getFullName())
                .email(s.getUser().getEmail())
                .companyName(s.getCompanyName())
                .csrTaxId(s.getCsrTaxId())
                .totalFundedAmount(s.getTotalFundedAmount() != null ? s.getTotalFundedAmount() : BigDecimal.ZERO)
                .totalMealsFunded(s.getTotalMealsFunded() != null ? s.getTotalMealsFunded() : 0)
                .createdAt(s.getCreatedAt())
                .build();
    }
}
