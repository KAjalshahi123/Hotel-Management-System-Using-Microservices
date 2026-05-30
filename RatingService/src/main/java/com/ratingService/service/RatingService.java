package com.ratingService.service;

import com.ratingService.entities.Rating;

import java.util.List;

public interface RatingService {

    // crete
Rating crete(Rating rating);


    //get all ratings

List<Rating> getReating();


    // get all by userid

    List<Rating> getReatingByUserId(String userId);

    // get all hotal
    List<Rating> getRatingByHotelId(String hotalId);
}
