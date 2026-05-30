package com.hotel.HotelService.contoller;

import com.hotel.HotelService.Entity.hotel_entity;
import com.hotel.HotelService.serviceHotel.Service_hotel;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/hotels")
public class hotelController {

    @Autowired
    private Service_hotel serviceHotel;

    // create hotel

    @PostMapping
    public ResponseEntity<hotel_entity> createhotel(
            @RequestBody hotel_entity hotelEntity) {
           String hotelId = UUID.randomUUID().toString();
           hotelEntity.setId(hotelId);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(serviceHotel.create(hotelEntity));
    }
// single
    @GetMapping("/{hotelId}")
    public ResponseEntity<hotel_entity>getById(@PathVariable String hotelId){
        return ResponseEntity.status(HttpStatus.OK).body(serviceHotel.get(hotelId));
    }
    // all

    @GetMapping
    public ResponseEntity<List<hotel_entity>> getAll(){
        return ResponseEntity.ok(serviceHotel.getAll());
    }

    @PutMapping("/{hotelId}")
    public ResponseEntity<hotel_entity> updateHotel(
            @RequestBody hotel_entity hotelEntity,
            @PathVariable String hotelId
    ) {

        hotelEntity.setId(hotelId);

        hotel_entity updatedHotel =
                serviceHotel.update(hotelEntity);

        return ResponseEntity.ok(updatedHotel);
    }

    @DeleteMapping("/{hotelId}")
    public ResponseEntity<String> deleteHotel(
            @PathVariable String hotelId
    ) {

        serviceHotel.delete(hotelId);

        return ResponseEntity.ok("Hotel deleted successfully");
    }

}