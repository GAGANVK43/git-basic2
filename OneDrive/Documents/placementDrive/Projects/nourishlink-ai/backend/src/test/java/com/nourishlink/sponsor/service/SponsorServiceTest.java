package com.nourishlink.sponsor.service;

import com.nourishlink.sponsor.dto.CreateSponsorRequest;
import com.nourishlink.sponsor.dto.SponsorDto;
import com.nourishlink.sponsor.entity.Sponsor;
import com.nourishlink.sponsor.repository.SponsorRepository;
import com.nourishlink.user.entity.User;
import com.nourishlink.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SponsorServiceTest {

    @Mock
    private SponsorRepository sponsorRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private SponsorServiceImpl sponsorService;

    private User user;
    private Sponsor sponsor;

    @BeforeEach
    void setUp() {
        user = User.builder()
                .fullName("Tata CSR Foundation")
                .email("csr@tata.com")
                .phoneNumber("+919876543210")
                .build();
        user.setId(UUID.randomUUID());

        sponsor = Sponsor.builder()
                .id(UUID.randomUUID())
                .user(user)
                .companyName("Tata Trust")
                .csrTaxId("CSR-TATA-999")
                .totalFundedAmount(new BigDecimal("50000.00"))
                .totalMealsFunded(2000)
                .build();
    }

    @Test
    @DisplayName("registerSponsor - Success")
    void registerSponsor_Success() {
        CreateSponsorRequest req = new CreateSponsorRequest("Tata Trust", "CSR-TATA-999");
        when(userRepository.findByEmail(user.getEmail())).thenReturn(Optional.of(user));
        when(sponsorRepository.findByUserId(user.getId())).thenReturn(Optional.empty());
        when(sponsorRepository.save(any(Sponsor.class))).thenReturn(sponsor);

        SponsorDto dto = sponsorService.registerSponsor(user.getEmail(), req);

        assertThat(dto).isNotNull();
        assertThat(dto.getCompanyName()).isEqualTo("Tata Trust");
        verify(sponsorRepository, times(1)).save(any(Sponsor.class));
    }

    @Test
    @DisplayName("getLeaderboard - Returns Top Corporate Donors")
    void getLeaderboard_Success() {
        when(sponsorRepository.findTopSponsors()).thenReturn(List.of(sponsor));

        List<SponsorDto> leaderboard = sponsorService.getLeaderboard();

        assertThat(leaderboard).hasSize(1);
        assertThat(leaderboard.get(0).getTotalMealsFunded()).isEqualTo(2000);
    }
}
