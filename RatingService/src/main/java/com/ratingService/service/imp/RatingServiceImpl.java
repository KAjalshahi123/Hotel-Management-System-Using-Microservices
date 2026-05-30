package com.ratingService.service.imp;

import com.ratingService.entities.Rating;
import com.ratingService.repository.RatingRepository;
import com.ratingService.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class RatingServiceImpl implements RatingService {

    @Autowired
   private RatingRepository ratingRepository;
    @Override
    public Rating crete(Rating rating) {

        return ratingRepository.save(rating);
    }

    @Override
    public List<Rating> getReating() {
        return ratingRepository.findAll();
    }

    @Override
    public List<Rating> getReatingByUserId(String userId) {
        return  ratingRepository.findByUserId(userId);
    }

    @Override
    public List<Rating> getRatingByHotelId(String hotalId) {

        return ratingRepository.findByHotelId(hotalId);

    }
}
