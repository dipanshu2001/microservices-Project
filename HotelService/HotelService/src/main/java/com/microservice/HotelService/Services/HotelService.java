package com.microservice.HotelService.Services;

import com.microservice.HotelService.Entities.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HotelService {
    Hotel create(Hotel hotel);
    List<Hotel> getAllHotels();
    Hotel getHotel(String id);
}
