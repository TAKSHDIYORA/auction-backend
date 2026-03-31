package com.example.auction_backend.controller;

import com.example.auction_backend.dto.BidRequest;
import com.example.auction_backend.model.Bid;
import com.example.auction_backend.model.Event;
import com.example.auction_backend.model.Product;
import com.example.auction_backend.model.User;
import com.example.auction_backend.service.BidService;
import com.example.auction_backend.service.ProductService;
import com.example.auction_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bid")
public class BidController {

    @Autowired
    private BidService bidService;


    @PostMapping("/place")
    public ResponseEntity<?> placeABid(@RequestBody BidRequest bidRequest, @AuthenticationPrincipal UserDetails userDetails){
      String userName = userDetails.getUsername();
      try {
          bidService.placeBid(bidRequest, userName);
          return ResponseEntity.ok("Bid placed successfully");
      } catch (IllegalStateException e) {
          return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
      }catch (IllegalArgumentException e){
          return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
      } catch (Exception e) {
          return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
      }

    }

    @GetMapping("/productBids/{productId}")
    public ResponseEntity<?> getBidsOnProduct(@PathVariable Long productId){
         return ResponseEntity.ok(bidService.getBidsOnProduct(productId));
    }
    @GetMapping("/myBids/{userId}")
    public ResponseEntity<?> getMyBids(@PathVariable Long userId){

        return ResponseEntity.ok(bidService.getMyBids(userId));
    }

}
