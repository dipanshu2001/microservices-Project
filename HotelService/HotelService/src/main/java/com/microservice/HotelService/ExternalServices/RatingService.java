package com.microservice.HotelService.ExternalServices;

import com.microservice.HotelService.Entities.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "RATINGSERVICE")
public interface RatingService {
    @GetMapping("/ratings/hotels/{hotelId}")
    List<Rating> getRatingByHotelId(@PathVariable("hotelId") String hotelId);
}
