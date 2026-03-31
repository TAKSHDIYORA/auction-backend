package com.example.auction_backend.controller;

import com.example.auction_backend.model.Product;
import com.example.auction_backend.service.EventService;
import com.example.auction_backend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private EventService eventService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/add/{id}")
    public ResponseEntity<?> addProduct(@RequestBody Product product, @PathVariable Long id){
        product.setEvent(eventService.getEvent(id));
        return ResponseEntity.ok(productService.addProduct(product));
    }
    @GetMapping("/event/{eventId}")
    public ResponseEntity<?> getProductByEvent(@PathVariable Long eventId){
        return ResponseEntity.ok(productService.getProductByEvent(eventId));
    }
}

