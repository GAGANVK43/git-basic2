package com.nourishlink.food.repository;

import com.nourishlink.food.entity.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface FoodItemRepository extends JpaRepository<FoodItem, UUID> {
    List<FoodItem> findByRestaurantId(UUID restaurantId);
    List<FoodItem> findByStatus(String status);
    
    @Query("SELECT f FROM FoodItem f WHERE f.status = :status AND f.category = :category")
    List<FoodItem> findByStatusAndCategory(@Param("status") String status, @Param("category") String category);
}
