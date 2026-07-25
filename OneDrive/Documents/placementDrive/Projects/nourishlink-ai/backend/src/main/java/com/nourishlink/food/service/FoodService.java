package com.nourishlink.food.service;

import com.nourishlink.common.exception.ResourceNotFoundException;
import com.nourishlink.food.dto.CreateFoodRequest;
import com.nourishlink.food.dto.FoodItemDto;
import com.nourishlink.food.entity.FoodItem;
import com.nourishlink.food.repository.FoodItemRepository;
import com.nourishlink.restaurant.entity.Restaurant;
import com.nourishlink.restaurant.repository.RestaurantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class FoodService {

    private final FoodItemRepository foodItemRepository;
    private final RestaurantRepository restaurantRepository;

    public FoodService(FoodItemRepository foodItemRepository, RestaurantRepository restaurantRepository) {
        this.foodItemRepository = foodItemRepository;
        this.restaurantRepository = restaurantRepository;
    }

    @Transactional
    public FoodItemDto createFoodListing(CreateFoodRequest request) {
        Restaurant restaurant = restaurantRepository.findById(request.getRestaurantId())
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with ID: " + request.getRestaurantId()));

        ZonedDateTime now = ZonedDateTime.now();
        ZonedDateTime expiryTime = now.plusHours(request.getExpiryHoursLeft());

        FoodItem foodItem = FoodItem.builder()
                .restaurant(restaurant)
                .title(request.getTitle())
                .description(request.getDescription())
                .category(request.getCategory().toUpperCase())
                .cuisine(request.getCuisine())
                .isVeg(request.isVeg())
                .quantityKg(request.getQuantityKg())
                .servingsCount(request.getServingsCount())
                .preparedTime(now)
                .expiryTime(expiryTime)
                .storageTempCelsius(request.getStorageTempCelsius())
                .packagingType(request.getPackagingType())
                .imageUrl(request.getImageUrl())
                .status("AVAILABLE")
                .freshnessScore(98)
                .pricePerKg(request.getPricePerKg())
                .build();

        foodItemRepository.save(foodItem);
        return mapToDto(foodItem);
    }

    public List<FoodItemDto> getAvailableFoodListings(String category) {
        List<FoodItem> items;
        if (category != null && !category.isBlank()) {
            items = foodItemRepository.findByStatusAndCategory("AVAILABLE", category.toUpperCase());
        } else {
            items = foodItemRepository.findByStatus("AVAILABLE");
        }
        return items.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public FoodItemDto getFoodItemById(UUID id) {
        FoodItem foodItem = foodItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Food item not found with ID: " + id));
        return mapToDto(foodItem);
    }

    @Transactional
    public FoodItemDto reserveFoodItem(UUID id) {
        FoodItem foodItem = foodItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Food item not found with ID: " + id));

        if (!"AVAILABLE".equals(foodItem.getStatus())) {
            throw new IllegalStateException("Food item is not available for reservation. Current status: " + foodItem.getStatus());
        }

        foodItem.setStatus("RESERVED");
        foodItemRepository.save(foodItem);
        return mapToDto(foodItem);
    }

    public FoodItemDto mapToDto(FoodItem item) {
        return FoodItemDto.builder()
                .id(item.getId())
                .restaurantId(item.getRestaurant().getId())
                .restaurantName(item.getRestaurant().getName())
                .restaurantAddress(item.getRestaurant().getAddress())
                .title(item.getTitle())
                .description(item.getDescription())
                .category(item.getCategory())
                .cuisine(item.getCuisine())
                .isVeg(item.isVeg())
                .quantityKg(item.getQuantityKg())
                .servingsCount(item.getServingsCount())
                .preparedTime(item.getPreparedTime())
                .expiryTime(item.getExpiryTime())
                .storageTempCelsius(item.getStorageTempCelsius())
                .packagingType(item.getPackagingType())
                .imageUrl(item.getImageUrl())
                .status(item.getStatus())
                .freshnessScore(item.getFreshnessScore())
                .pricePerKg(item.getPricePerKg())
                .createdAt(item.getCreatedAt())
                .build();
    }
}
