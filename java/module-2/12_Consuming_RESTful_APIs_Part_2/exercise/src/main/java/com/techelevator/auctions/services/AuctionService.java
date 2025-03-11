package com.techelevator.auctions.services;

import com.techelevator.auctions.model.Auction;
import com.techelevator.util.BasicLogger;
import org.springframework.core.io.Resource;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import static org.springframework.http.MediaType.APPLICATION_JSON;

public class AuctionService {

    public static String API_BASE_URL = "http://localhost:3000/auctions";
    private RestClient restClient = RestClient.create(API_BASE_URL);


    public Auction add(Auction newAuction) {
        Auction result = null;
        try {
            result = restClient.post()
                    .contentType(APPLICATION_JSON)
                    .body(newAuction)
                    .retrieve()
                    .body(Auction.class);

        } catch (RestClientResponseException e) {
            BasicLogger.log(e.getStatusCode().value() + " : " + e.getStatusText());
        } catch (ResourceAccessException e) {
            BasicLogger.log(e.getMessage());
        }
        return result;
    }

    public boolean update(Auction updatedAuction) {
        boolean result = false;
        try {
            restClient.put()
                    .uri("/"+updatedAuction.getId())
                    .contentType(APPLICATION_JSON)
                    .body(updatedAuction)
                    .retrieve()
                    .toBodilessEntity();
            result = true;
        } catch (RestClientResponseException e) {
            BasicLogger.log(e.getStatusCode().value() + " : " + e.getStatusText());
        } catch (ResourceAccessException e) {
            BasicLogger.log(e.getMessage());
        }
        return result;
    }

    public boolean delete(int auctionId) {
        boolean result = false;
        try{
            restClient.delete()
                    .uri("/" + auctionId)
                    .retrieve()
                    .toBodilessEntity();
            result = true;
        } catch (RestClientResponseException e){
            BasicLogger.log(e.getStatusCode().value() + " : " + e.getMessage());
        } catch (ResourceAccessException e){
            BasicLogger.log(e.getMessage());
        }
        return result;
    }

    public Auction[] getAllAuctions() {

        Auction[] auctions = null;
        try {
            auctions = restClient.get()
                    .retrieve()
                    .body(Auction[].class);

        } catch (RestClientResponseException e) {
            BasicLogger.log(e.getStatusCode().value() + " : " + e.getStatusText());
        } catch (ResourceAccessException e) {
            BasicLogger.log(e.getMessage());
        }
        return auctions;
    }

    public Auction getAuction(int id) {

        Auction auction = null;
        try {
            auction = restClient.get()
                    .uri("/" + id)
                    .retrieve()
                    .body(Auction.class);

        } catch (RestClientResponseException e) {
            BasicLogger.log(e.getStatusCode().value() + " : " + e.getStatusText());
        } catch (ResourceAccessException e) {
            BasicLogger.log(e.getMessage());
        }
        return auction;
    }

    public Auction[] getAuctionsMatchingTitle(String title) {

        Auction[] auctions = null;
        try {
            auctions = restClient.get()
                    .uri("?title_like=" + title)
                    .retrieve()
                    .body(Auction[].class);

        } catch (RestClientResponseException e) {
            BasicLogger.log(e.getStatusCode().value() + " : " + e.getStatusText());
        } catch (ResourceAccessException e) {
            BasicLogger.log(e.getMessage());
        }
        return auctions;
    }

    public Auction[] getAuctionsAtOrBelowPrice(double price) {

        Auction[] auctions = null;
        try {
            auctions = restClient.get()
                    .uri("?currentBid_lte=" + price)
                    .retrieve()
                    .body(Auction[].class);

        } catch (RestClientResponseException e) {
            BasicLogger.log(e.getStatusCode().value() + " : " + e.getStatusText());
        } catch (ResourceAccessException e) {
            BasicLogger.log(e.getMessage());
        }
        return auctions;
    }

}
