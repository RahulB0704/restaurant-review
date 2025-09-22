package com.example.restaurant_review.Controller;


import com.example.restaurant_review.DTO.ReviewDto;
import com.example.restaurant_review.Service.ReviewService;
import com.example.restaurant_review.entity.Review;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
    @Autowired
    private ReviewService reviewService;

    @PostMapping("/restaurant/{restaurantId}")
    public ResponseEntity<ReviewDto> submit(@PathVariable Long restaurantId, @RequestBody Review review) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reviewService.submitReview(restaurantId, review));
    }

    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<ReviewDto>> listForRestaurant(@PathVariable Long restaurantId) {
        return ResponseEntity.ok(reviewService.getReviewsForRestaurant(restaurantId));
    }

    @PostMapping("/approve/{id}")
    public ResponseEntity<ReviewDto> approve(@PathVariable Long id) {
        // secure this endpoint for admin
        return ResponseEntity.ok(reviewService.approveReview(id));
    }
}
