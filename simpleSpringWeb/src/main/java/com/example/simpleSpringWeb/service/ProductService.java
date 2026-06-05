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

    List<Product> products = new ArrayList<>(Arrays.asList(
        new Product(101,"Iphone",50000),
        new Product(102,"Ipad",35000),
        new Product(103,"Laptop",69000))
    );

    public List<Product> getProducts(){
        return products;
    }
    public Product getProductById(int prodId){
        for(int i = 0;i < products.size();i++){
            if(products.get(i).getProdId() == prodId){
                return products.get(i);
            }
        }
        return new Product(0,"Not Found",0);
    }
    public void addProduct(Product prod){
        products.add(prod);
    }
    public void updateProduct(Product prod){
        int index = 0;
        for(int i = 0;i < products.size();i++) {
            if(products.get(i).getProdId() == prod.getProdId()){
                index = i;
            }
        }
        products.set(index,prod);
    }
    public void deleteProduct(int prodId){
        products.removeIf(p -> p.getProdId() == prodId);
    }

}
