package com.hotel.HotelService.serviceHotel;

import com.hotel.HotelService.Entity.hotel_entity;

import java.util.List;

public interface Service_hotel {

    hotel_entity create(hotel_entity hotel_entity1);

    hotel_entity get(String id);

    List<hotel_entity> getAll();

    hotel_entity update(hotel_entity hotelEntity);

    void delete(String id);
}