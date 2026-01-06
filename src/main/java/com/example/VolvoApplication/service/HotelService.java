package com.example.VolvoApplication.service;

import com.example.VolvoApplication.model.Hotel;
import java.util.List;

public interface HotelService {

    void insertHotelData(Hotel hotel);


    List<Hotel> getAllHotels();

    List<Hotel> getHotelsByName(String name);
}
