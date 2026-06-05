package com.example.simpleSpringWeb.service;
import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.simpleSpringWeb.model.Product;
import com.example.simpleSpringWeb.repository.*;

@Service
public class ProductService {
    @Autowired
    ProductRepo repo;

    // List<Product> products = new ArrayList<>(Arrays.asList(
    //     new Product(101,"Iphone",50000),
    //     new Product(102,"Ipad",35000),
    //     new Product(103,"Laptop",69000))
    // );

    public List<Product> getProducts(){
        return repo.findAll();
    }
    public Product getProductById(int prodId){
        return repo.findById(prodId).orElse(new Product());
    }
            
    public void addProduct(Product prod){
        repo.save(prod);
    }
    public void updateProduct(Product prod){
        repo.save(prod);
    }
    public void deleteProduct(int prodId){
        repo.deleteById(prodId);
    }

}
