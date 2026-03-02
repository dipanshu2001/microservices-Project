package com.microservice.HotelService.Controllers;

import com.microservice.HotelService.Entities.Hotel;
import com.microservice.HotelService.Services.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
public class HotelController {
    @Autowired
    private HotelService hotelService;
    @PostMapping
    public ResponseEntity<Hotel> createUser(@RequestBody Hotel hotel){
        Hotel hotel1=hotelService.create(hotel);
        return ResponseEntity.status(HttpStatus.CREATED).body(hotel1);
    }
    @GetMapping("/{hotelId}")
    public ResponseEntity<Hotel> getSingleUser(@PathVariable String hotelId){
        Hotel user=hotelService.getHotel(hotelId);
        return ResponseEntity.ok(user);
    }
    @GetMapping
    public ResponseEntity<List<Hotel>> getAllUsers(){
        List<Hotel> allHotels=hotelService.getAllHotels();
        return ResponseEntity.ok(allHotels);
    }
}
