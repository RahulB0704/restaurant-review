package com.example.restaurant_review.Service;

import com.example.restaurant_review.DTO.ReviewDto;
import com.example.restaurant_review.Exception.ResourceNotFoundException;
import com.example.restaurant_review.Mapper.MapperUtil;
import com.example.restaurant_review.entity.Restaurant;
import com.example.restaurant_review.entity.Review;
import com.example.restaurant_review.entity.ReviewStatus;
import com.example.restaurant_review.repository.RestaurantRepository;
import com.example.restaurant_review.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ReviewService {
    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    public ReviewDto submitReview(Long restaurantId, Review review) {
        Restaurant r = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));
        review.setRestaurant(r);
        review.setStatus(ReviewStatus.PENDING);
        Review saved = reviewRepository.save(review);
        return MapperUtil.toDto(saved);
    }

    public List<ReviewDto> getReviewsForRestaurant(Long restaurantId) {
        return reviewRepository.findByRestaurantId(restaurantId).stream().map(MapperUtil::toDto).collect(Collectors.toList());
    }

    public ReviewDto approveReview(Long reviewId) {
        Review rv = reviewRepository.findById(reviewId).orElseThrow(() -> new ResourceNotFoundException("Review not found"));
        rv.setStatus(ReviewStatus.APPROVED);
        return MapperUtil.toDto(reviewRepository.save(rv));
    }
}
