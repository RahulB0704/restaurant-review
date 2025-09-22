package com.example.restaurant_review.DTO;
import com.example.restaurant_review.entity.PriceRange;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestaurantDto {
    private Long id;
    private String name;
    private String cuisineType;
    private String address;
    private PriceRange priceRange;
    private Double averageRating;
}
