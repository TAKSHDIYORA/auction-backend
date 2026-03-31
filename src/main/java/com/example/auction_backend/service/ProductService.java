package com.example.auction_backend.service;

import com.example.auction_backend.model.Product;
import com.example.auction_backend.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {
    @Autowired
     private ProductRepository productRepository;
    @Transactional
    public Product addProduct(Product product){
        product.setCurrentPrice(product.getStartingPrice());
        return productRepository.save(product);
    }
    public Product getProduct(Long id){
        return productRepository.findById(id).get();
    }

    public List<Product> getProductByEvent(Long eventId){
        return productRepository.findByEventId(eventId);
    }
}
