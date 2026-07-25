package com.nourishlink.order.repository;

import com.nourishlink.order.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {

    Page<Order> findByNgoId(UUID ngoId, Pageable pageable);

    Page<Order> findByRestaurantId(UUID restaurantId, Pageable pageable);

    Page<Order> findByOrderStatus(String orderStatus, Pageable pageable);

    List<Order> findByOrderStatusIn(List<String> statuses);

    boolean existsByFoodItemIdAndOrderStatusNotIn(UUID foodItemId, List<String> inactiveStatuses);
}
