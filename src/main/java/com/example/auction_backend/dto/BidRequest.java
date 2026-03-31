package com.example.auction_backend.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class BidRequest {
   private  Long productId;
   private int price;
}
