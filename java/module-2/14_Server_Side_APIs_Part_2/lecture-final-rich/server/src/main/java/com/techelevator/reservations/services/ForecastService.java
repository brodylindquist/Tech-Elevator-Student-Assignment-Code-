package com.techelevator.reservations.services;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ForecastService {

    private final String BASE_NWS_API_URL = "https://api.weather.gov/alerts/active/area/";

    private RestClient nwsClient;

    public ForecastService(){
        this.nwsClient = RestClient.create(BASE_NWS_API_URL);
    }

    public Object getAlerts(String stateCode){
        return nwsClient.get().uri("/{state}", stateCode).retrieve().body(Object.class);
    }
}
