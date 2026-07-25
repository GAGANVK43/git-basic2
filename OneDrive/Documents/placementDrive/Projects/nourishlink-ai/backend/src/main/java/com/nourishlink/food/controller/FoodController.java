package com.nourishlink.food.controller;

import com.nourishlink.common.dto.ApiResponse;
import com.nourishlink.food.dto.CreateFoodRequest;
import com.nourishlink.food.dto.FoodItemDto;
import com.nourishlink.food.service.FoodService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/food-items")
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_RESTAURANT_OWNER') or hasAuthority('RESTAURANT_OWNER')")
    public ResponseEntity<ApiResponse<FoodItemDto>> createFoodItem(
            Principal principal,
            @Valid @RequestBody CreateFoodRequest request) {
        FoodItemDto created = foodService.createFoodListing(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Food item listed successfully", created));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FoodItemDto>> getFoodItemById(@PathVariable UUID id) {
        FoodItemDto dto = foodService.getFoodItemById(id);
        return ResponseEntity.ok(ApiResponse.success(dto));
    }

    @GetMapping("/available")
    public ResponseEntity<ApiResponse<List<FoodItemDto>>> getAvailableFoodItems(
            @RequestParam(required = false) String category) {
        List<FoodItemDto> items = foodService.getAvailableFoodListings(category);
        return ResponseEntity.ok(ApiResponse.success(items));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAuthority('ROLE_RESTAURANT_OWNER') or hasAuthority('RESTAURANT_OWNER') or hasAuthority('ROLE_SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<FoodItemDto>> updateStatus(@PathVariable UUID id) {
        FoodItemDto updated = foodService.reserveFoodItem(id);
        return ResponseEntity.ok(ApiResponse.success("Food item reserved", updated));
    }
}
