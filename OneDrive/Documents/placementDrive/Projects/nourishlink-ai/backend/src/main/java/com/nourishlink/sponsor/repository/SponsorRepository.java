package com.nourishlink.sponsor.repository;

import com.nourishlink.sponsor.entity.Sponsor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SponsorRepository extends JpaRepository<Sponsor, UUID> {
    Optional<Sponsor> findByUserId(UUID userId);
    Optional<Sponsor> findFirstByUserId(UUID userId);

    @Query("SELECT s FROM Sponsor s ORDER BY s.totalFundedAmount DESC")
    List<Sponsor> findTopSponsors();
}
