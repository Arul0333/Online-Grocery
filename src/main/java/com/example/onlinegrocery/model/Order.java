package com.example.onlinegrocery.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToMany
    private List<Product> products;

    public Order() {
    }

    public Order(User user, List<Product> products) {
        this.user = user;
        this.products = products;
    }

    // Getters and Setters
}
