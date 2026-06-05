package com.example.simpleSpringWeb.repository;
import com.example.simpleSpringWeb.model.Product;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product,Integer> {
    
}
