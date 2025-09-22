package com.example.restaurant_review.Mapper;

import com.example.restaurant_review.DTO.RestaurantDto;
import com.example.restaurant_review.DTO.ReviewDto;
import com.example.restaurant_review.entity.Restaurant;
import com.example.restaurant_review.entity.Review;

import java.util.Optional;

public class MapperUtil {
    public static RestaurantDto toDto(Restaurant r, Double avg) {
        return RestaurantDto.builder()
                .id(r.getId())
                .name(r.getName())
                .cuisineType(r.getCuisineType())
                .address(r.getAddress())
                .priceRange(r.getPriceRange())
                .averageRating(avg)
                .build();
    }

    public static ReviewDto toDto(Review r) {
        return ReviewDto.builder()
                .id(r.getId())
                .rating(r.getRating())
                .comment(r.getComment())
                .visitDate(r.getVisitDate())
                .status(r.getStatus())
                .restaurantId(r.getRestaurant() != null ? r.getRestaurant().getId() : null)
                .build();
    }
}
