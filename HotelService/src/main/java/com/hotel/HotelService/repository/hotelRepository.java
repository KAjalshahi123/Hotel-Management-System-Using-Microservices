package com.hotel.HotelService.repository;

import com.hotel.HotelService.Entity.hotel_entity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface hotelRepository extends JpaRepository<hotel_entity, String> {
}
