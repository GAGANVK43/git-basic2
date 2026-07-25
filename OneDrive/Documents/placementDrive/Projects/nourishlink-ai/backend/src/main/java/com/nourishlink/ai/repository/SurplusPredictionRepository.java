package com.nourishlink.ai.repository;

import com.nourishlink.ai.entity.SurplusPrediction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SurplusPredictionRepository extends JpaRepository<SurplusPrediction, UUID> {
    List<SurplusPrediction> findByRestaurantIdOrderByCreatedAtDesc(UUID restaurantId);
}
