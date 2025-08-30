package com.ar.rating.services.impl;

import com.ar.rating.entities.Rating;
import com.ar.rating.repository.RatingRepository;
import com.ar.rating.services.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RatingServiceImpl implements RatingService {

    @Autowired
    private RatingRepository repository;

    @Override
    public Rating create(Rating rating) {
        return repository.save(rating);
    }

    @Override
    public List<Rating> getRatings() {
        return repository.findAll();
    }

    @Override
    public List<Rating> byGetRatingByUserId(String userId) {
        return repository.findByUserId(userId);
    }

    @Override
    public List<Rating> byGetRatingByHotelId(String hotelId) {
        return repository.findByHotelId(hotelId);
    }
}
