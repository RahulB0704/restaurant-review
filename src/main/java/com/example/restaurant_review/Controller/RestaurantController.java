package com.example.restaurant_review.Controller;

import com.example.restaurant_review.Common.PagedResponse;
import com.example.restaurant_review.DTO.RestaurantDto;
import com.example.restaurant_review.Service.RestaurantService;
import com.example.restaurant_review.entity.Restaurant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {
    @Autowired
    private RestaurantService restaurantService;

    @PostMapping
    public ResponseEntity<RestaurantDto> create(@RequestBody Restaurant restaurant) {
        return ResponseEntity.status(HttpStatus.CREATED).body(restaurantService.create(restaurant));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestaurantDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(restaurantService.getById(id));
    }

    @GetMapping
    public ResponseEntity<PagedResponse<RestaurantDto>> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(restaurantService.list(page, size));
    }

    @GetMapping("/top")
    public ResponseEntity<List<RestaurantDto>> topByCuisine(@RequestParam String cuisine) {
        return ResponseEntity.ok(restaurantService.top3ByCuisine(cuisine));
    }
}
