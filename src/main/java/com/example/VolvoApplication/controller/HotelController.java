package com.example.VolvoApplication.controller;

import com.example.VolvoApplication.model.Hotel;
import com.example.VolvoApplication.service.HotelService;
import com.example.VolvoApplication.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotel")
//@CrossOrigin(origins = "http://localhost:3000")
public class HotelController {

    @Autowired
    private HotelService hotelService;

    @Autowired
    private JwtService jwtService;


    @PostMapping("/insert")
    public ResponseEntity<String> insertHotelData(@RequestBody Hotel hotel) {
        try {
            hotelService.insertHotelData(hotel);
            return new ResponseEntity<>("Hotel inserted successfully!", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Failed to insert hotel", HttpStatus.BAD_REQUEST);
        }
    }


    @GetMapping("/get")
    public ResponseEntity<List<Hotel>> getHotels() {
        try {
            List<Hotel> hotels = hotelService.getAllHotels();
            return ResponseEntity.ok(hotels);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @GetMapping("/getByName/{name}")
    public ResponseEntity<List<Hotel>>  getHotelsByName(@PathVariable String name){
        try{
            List<Hotel> hotels=hotelService.getHotelsByName(name);
            return hotels != null
                    ? new ResponseEntity<>(hotels, HttpStatus.OK)
                    : new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
}


}
