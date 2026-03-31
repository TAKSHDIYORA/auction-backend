package com.example.auction_backend.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  String name;
    @Lob
    private  String description;
    private double startingPrice;
    private double currentPrice;
    @ManyToOne(fetch= FetchType.LAZY)
    @JoinColumn(name="eventId")
    @JsonBackReference
    private Event event;
}
