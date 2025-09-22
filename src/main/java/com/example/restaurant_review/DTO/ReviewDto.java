package com.example.restaurant_review.DTO;

import com.example.restaurant_review.entity.ReviewStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewDto {
    private Long id;
    private int rating;
    private String comment;
    private LocalDate visitDate;
    private ReviewStatus status;
    private Long restaurantId;
}