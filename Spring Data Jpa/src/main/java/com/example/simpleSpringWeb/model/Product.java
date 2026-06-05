package com.example.simpleSpringWeb.model;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Component
@Entity
public class Product{
    @Id
    private Integer prodId;
    private String prodName;
    private Integer price;

    public Product(){

    }
    public Product(Integer id,String name,Integer price){
        this.prodId = id;
        this.prodName = name;
        this.price = price;
    }
    public Integer getProdId(){
        return prodId;
    }
    public void setProdId(Integer prodId){
        this.prodId = prodId;
    }
    public String getProdName(){
        return prodName;
    }
    public void setProdName(String prodName){
        this.prodName = prodName;
    }
    public Integer getPrice(){
        return price;
    }
    public void setPrice(Integer price){
        this.price = price;
    }
}
