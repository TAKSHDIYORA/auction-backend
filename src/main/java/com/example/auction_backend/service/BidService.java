package com.example.auction_backend.service;

import com.example.auction_backend.dto.BidRequest;
import com.example.auction_backend.model.Bid;
import com.example.auction_backend.model.Event;
import com.example.auction_backend.model.Product;
import com.example.auction_backend.model.User;
import com.example.auction_backend.repository.BidRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BidService {
    @Autowired
    private UserService userService;
    @Autowired
    private ProductService productService;
    @Autowired
    private BidRepository bidRepository;

    @Transactional
    public void placeBid(BidRequest bidRequest,String userName) throws IllegalArgumentException,IllegalStateException{
        Long productId = bidRequest.getProductId();

        int price = bidRequest.getPrice();
        User user = userService.getUserByUsername(userName);
        Optional<Bid> hbid = bidRepository.findFirstByProductIdOrderByPriceDesc(productId);
        Bid highestBid = null;
        if(hbid.isPresent()){
             highestBid =hbid.get();
        }
        if(highestBid!=null&&user.getId().equals(highestBid.getUser().getId())){
            throw new IllegalArgumentException("you are the highest bidder!!");
        }
        Product product = productService.getProduct(productId);
        if(price>product.getCurrentPrice()+product.getCurrentPrice()*0.75){
            throw new IllegalArgumentException("Your bid is too much higher than expected!!");
        }
        Event event = product.getEvent();
        LocalDateTime now = LocalDateTime.now();
        if(now.isBefore(event.getStartTime())){
            throw new IllegalStateException("Bidding is not started yet!!");
        }
        if(now.isAfter(event.getEndTime())){
            throw new IllegalStateException("Bidding is closed!! ");
        }
        if(price<=product.getCurrentPrice()){
            throw new IllegalStateException("Amount is less place a higher bid");
        }
        Bid bid = new Bid(product,user,price);
        bidRepository.save(bid);
    }

    public List<Bid>getBidsOnProduct(Long productId){
        return bidRepository.findByProductId(productId);
    }
    public List<Bid>getMyBids(Long userId){
        return bidRepository.findByUserId(userId);
    }


}
