package com.example.restaurant_review.repository;

import com.example.restaurant_review.entity.Restaurant;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
    @Query("SELECT r FROM Restaurant r WHERE r.cuisineType = :cuisine ORDER BY (SELECT COALESCE(AVG(rv.rating),0) FROM Review rv WHERE rv.restaurant = r) DESC")
    List<Restaurant> findTopByCuisineOrderByRatingDesc(String cuisine, Pageable pageable);
}
