package com.example.auction_backend.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Bid {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "productId",referencedColumnName = "id")
    private  Product product;

    @ManyToOne
    @JoinColumn(name = "userId",referencedColumnName = "id")
    @JsonIgnoreProperties({"password","role"})
    private User user;

    private double price;

    public Bid(Product product, User user, double price) {
        this.product = product;
        this.user = user;
        this.price = price;
        if (this.product != null) {
            this.product.setCurrentPrice(price);
        }
    }
}
