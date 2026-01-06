package com.example.VolvoApplication.service.impl;

import com.example.VolvoApplication.model.Hotel;
import com.example.VolvoApplication.repository.HotelRepository;
import com.example.VolvoApplication.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import java.util.List;



@Service
public class HotelServiceImpl implements HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private MongoTemplate mongoTemplate;



    @Override
    public void insertHotelData(Hotel hotel) {
        hotelRepository.save(hotel);
    }


    @Override
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }


    @Override
    public List<Hotel> getHotelsByName(String name) {
        Query query = new Query();
        query.addCriteria(Criteria.where("name").regex(name, "i")); // Case-insensitive search
        return mongoTemplate.find(query, Hotel.class);



    }


}
