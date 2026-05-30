package com.hotel.HotelService.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "hotels")
@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
public class hotel_entity {
     @Id
   private  String id;
   private String name;
   private  String  location;
   private  String about;


}
