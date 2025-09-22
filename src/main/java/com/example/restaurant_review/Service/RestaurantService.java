package com.example.restaurant_review.Service;

import com.example.restaurant_review.Common.PagedResponse;
import com.example.restaurant_review.DTO.RestaurantDto;
import com.example.restaurant_review.Exception.ResourceNotFoundException;
import com.example.restaurant_review.Mapper.MapperUtil;
import com.example.restaurant_review.entity.Restaurant;
import com.example.restaurant_review.entity.Review;
import com.example.restaurant_review.repository.RestaurantRepository;
import com.example.restaurant_review.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class RestaurantService {
    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    public RestaurantDto create(Restaurant r) {
        Restaurant saved = restaurantRepository.save(r);
        return MapperUtil.toDto(saved, 0.0);
    }

    public RestaurantDto getById(Long id) {
        Restaurant r = restaurantRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));
        Double avg = reviewRepository.findByRestaurantId(id).stream()
                .mapToInt(Review::getRating).average().orElse(0.0);
        return MapperUtil.toDto(r, avg);
    }

    public PagedResponse<RestaurantDto> list(int page, int size) {
        PageRequest pr = PageRequest.of(page, size);
        Page<Restaurant> p = restaurantRepository.findAll(pr);
        List<RestaurantDto> content = p.getContent().stream()
                .map(r -> {
                    Double avg = reviewRepository.findByRestaurantId(r.getId()).stream().mapToInt(Review::getRating).average().orElse(0.0);
                    return MapperUtil.toDto(r, avg);
                }).collect(Collectors.toList());
        return PagedResponse.<RestaurantDto>builder()
                .content(content)
                .page(p.getNumber())
                .size(p.getSize())
                .totalElements(p.getTotalElements())
                .totalPages(p.getTotalPages())
                .build();
    }

    public List<RestaurantDto> top3ByCuisine(String cuisine) {
        List<Restaurant> list = restaurantRepository.findTopByCuisineOrderByRatingDesc(cuisine, PageRequest.of(0, 3));
        return list.stream().map(r -> {
            Double avg = reviewRepository.findByRestaurantId(r.getId()).stream().mapToInt(Review::getRating).average().orElse(0.0);
            return MapperUtil.toDto(r, avg);
        }).collect(Collectors.toList());
    }
}
