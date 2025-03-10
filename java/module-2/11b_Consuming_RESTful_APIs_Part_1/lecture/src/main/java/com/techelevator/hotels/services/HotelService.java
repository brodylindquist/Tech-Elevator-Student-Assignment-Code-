package com.techelevator.hotels.services;

import com.techelevator.hotels.model.Forecast;
import com.techelevator.hotels.model.Hotel;
import com.techelevator.hotels.model.Review;
import org.springframework.web.client.RestClient;

public class HotelService {

    private static final String API_BASE_URL = "http://localhost:3000";
    private final RestClient restClient = RestClient.create(API_BASE_URL);

    public Hotel[] listHotels() {
        return null;
    }

    public Review[] listReviews() {
        return null;
    }

    public Hotel getHotelById(int id) {
        return null;
    }

    public Review[] getReviewsByHotelId(int hotelId) {
        return null;
    }

    public Hotel[] getHotelsByStarRating(int stars) {
        return null;
    }

    public Forecast getWithCustomQuery(){
        return null;
    }

}
