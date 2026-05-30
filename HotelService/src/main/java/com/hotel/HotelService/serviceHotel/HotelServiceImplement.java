package com.hotel.HotelService.serviceHotel;

import com.hotel.HotelService.Entity.hotel_entity;
import com.hotel.HotelService.Exception.ResourceNotFoundException;
import com.hotel.HotelService.repository.hotelRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelServiceImplement implements Service_hotel {

    @Autowired
    private hotelRepository hotelRepository;

    // create
    @Override
    public hotel_entity create(hotel_entity hotel_entity1) {

        return hotelRepository.save(hotel_entity1);
    }

    // get single
    @Override
    public hotel_entity get(String id) {

        return hotelRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("hotel id not found "));
    }

    // get all
    @Override
    public List<hotel_entity> getAll() {

        return hotelRepository.findAll();
    }

    // update
    @Override
    public hotel_entity update(hotel_entity hotelEntity) {

        return hotelRepository.save(hotelEntity);
    }

    // delete
    @Override
    public void delete(String id) {

        hotelRepository.deleteById(id);
    }
}