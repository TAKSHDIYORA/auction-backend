package com.example.auction_backend.repository;

import com.example.auction_backend.model.Bid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BidRepository extends JpaRepository<Bid,Long> {
    List<Bid> findByProductId(Long productId);
    List<Bid> findByUserId(Long userId);
    Optional<Bid> findFirstByProductIdOrderByPriceDesc(Long productId);
}
