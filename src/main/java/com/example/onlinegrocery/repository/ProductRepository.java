package com.example.onlinegrocery.repository;

import com.example.onlinegrocery.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
