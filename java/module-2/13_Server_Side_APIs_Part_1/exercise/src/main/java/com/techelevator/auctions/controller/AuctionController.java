package com.techelevator.auctions.controller;

import com.techelevator.auctions.dao.AuctionDao;
import com.techelevator.auctions.dao.MemoryAuctionDao;
import com.techelevator.auctions.model.Auction;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auctions")
public class AuctionController {

    private AuctionDao auctionDao;

    public AuctionController() {
        this.auctionDao = new MemoryAuctionDao();//2147483648
    }

    @RequestMapping(method = RequestMethod.GET)
    public List<Auction>  list(@RequestParam(required = false) String title_like,
                               @RequestParam(required = false) Integer currentBid_lte){
        if (title_like == null && currentBid_lte == null){
            return auctionDao.getAuctions();
        }
        if (title_like == null && currentBid_lte != null){
            return auctionDao.getAuctionsByMaxBid(currentBid_lte);
        }
        if (title_like != null && currentBid_lte == null){
            return auctionDao.getAuctionsByTitle(title_like);
        }
        if (title_like != null && currentBid_lte != null){
            return auctionDao.getAuctionsByTitleAndMaxBid(title_like, currentBid_lte);
        }
        return null;
    }

    @RequestMapping(path = "/{id}", method = RequestMethod.GET)
    public Auction get(@PathVariable int id){
        return auctionDao.getAuctionById(id);
    }

    @RequestMapping(method = RequestMethod.POST)
    public Auction create(@RequestBody Auction newAuction){
        return auctionDao.createAuction(newAuction);
    }
}
