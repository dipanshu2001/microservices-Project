package com.microservice.HotelService.Services;

import com.microservice.HotelService.Entities.Hotel;
import com.microservice.HotelService.Entities.Rating;
import com.microservice.HotelService.Exceptions.ResourceNotFoundException;
import com.microservice.HotelService.ExternalServices.RatingService;
import com.microservice.HotelService.Repository.HotelRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
@Getter
@Setter
@RequiredArgsConstructor
@Service
public class HotelServiceImpl implements HotelService{
    @Autowired
    private final HotelRepository hotelRepository;
    @Autowired
    private RatingService ratingService;
    @Override
    public Hotel create(Hotel hotel) {
        String hotelId= UUID.randomUUID().toString();
        hotel.setId(hotelId);
       return hotelRepository.save(hotel);
    }

    @Override
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    @Override
    public Hotel getHotel(String id) {
        // Get Hotel from DB
        Hotel hotel= hotelRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Hotel not found with thid ID: "+id));
        // Call Rating Service using Feign Client
        List<Rating>ratings=ratingService.getRatingByHotelId(hotel.getId());
        hotel.setRatings(ratings);
        return hotel;
    }
}
