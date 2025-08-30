package com.ar.rating.services;

import com.ar.rating.entities.Rating;

import java.util.List;

public interface RatingService {

    //create
    Rating create(Rating rating);

    //get all ratings
    List<Rating> getRatings();

    //get all by UserId
    List<Rating> byGetRatingByUserId(String userId);

    //get all by Hotel
    List<Rating> byGetRatingByHotelId(String hotelId);
}
