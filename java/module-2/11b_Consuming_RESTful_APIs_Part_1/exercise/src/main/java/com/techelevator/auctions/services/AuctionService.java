package com.techelevator.auctions.services;

import com.techelevator.auctions.model.Auction;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

public class AuctionService {

    public static String API_BASE_URL = "http://localhost:3000/auctions";
    private RestClient restClient = RestClient.create(API_BASE_URL);


    public Auction[] getAllAuctions() {
        return restClient.get()
                .retrieve()
                .body(Auction[].class);
    }

    public Auction getAuction(int id) {
        Auction result = null;
        for (Auction auction : this.getAllAuctions()){
            if (auction.getId() == id){result = auction;}
        }
        return result;
    }

    public Auction[] getAuctionsMatchingTitle(String title) {
        List<Auction> result = new ArrayList<>();
        for (Auction auction : this.getAllAuctions()){
            if (auction.getTitle().equals(title)){result.add(auction);}
        }
        return result.toArray(new Auction[result.size()]);
    }

    public Auction[] getAuctionsAtOrBelowPrice(double price) {
        List<Auction> result = new ArrayList<>();
        for (Auction auction : this.getAllAuctions()){
            if (auction.getCurrentBid() <= price){result.add(auction);}
        }
        return result.toArray(new Auction[result.size()]);
    }

}
