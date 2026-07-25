package com.nourishlink.restaurant.repository;

import com.nourishlink.restaurant.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, UUID> {
    List<Restaurant> findByOwnerId(UUID ownerId);
    Optional<Restaurant> findFirstByOwnerId(UUID ownerId);
    Optional<Restaurant> findByFssaiLicense(String fssaiLicense);
    List<Restaurant> findByIsVerifiedTrue();
}
