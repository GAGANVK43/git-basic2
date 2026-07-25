package com.nourishlink.analytics.repository;

import com.nourishlink.analytics.entity.ImpactMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ImpactMetricRepository extends JpaRepository<ImpactMetric, UUID> {
    Optional<ImpactMetric> findByEntityIdAndEntityType(UUID entityId, String entityType);
    Optional<ImpactMetric> findFirstByEntityType(String entityType);
    List<ImpactMetric> findTop10ByOrderByTotalFoodRescuedKgDesc();
}
