package com.techelevator.auctions.services;

import com.techelevator.auctions.model.Auction;
import com.techelevator.util.BasicLogger;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

public class AuctionService {

    public static String API_BASE_URL = "http://localhost:3000/auctions";
    private RestClient restClient = RestClient.create(API_BASE_URL);


    public Auction add(Auction newAuction) {
        // place code here
        return null;
    }

    public boolean update(Auction updatedAuction) {
        // place code here
        return false;
    }

    public boolean delete(int auctionId) {
        // place code here
        return false;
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
