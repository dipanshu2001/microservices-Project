package com.microservice.RatingService.Service;

import com.microservice.RatingService.Entities.Rating;
import com.microservice.RatingService.Repository.RatingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RatingServiceImpl implements RatingService {

    // Final field + @RequiredArgsConstructor = Automatic Dependency Injection
    private final RatingRepository ratingRepository;

    @Override
    public Rating create(Rating rating) {
        // Generate a unique ID if not provided by the client
        rating.setRatingId(UUID.randomUUID().toString());
        return ratingRepository.save(rating);
    }

    @Override
    public List<Rating> getRatings() {
        return ratingRepository.findAll();
    }

    @Override
    public List<Rating> getRatingByUserId(String userId) {
        // Fixed: Now calling findByUserId instead of findByHotelId
        return ratingRepository.findByUserId(userId);
    }

    @Override
    public List<Rating> getRatingByHotelId(String hotelId) {
        return ratingRepository.findByHotelId(hotelId);
    }
}