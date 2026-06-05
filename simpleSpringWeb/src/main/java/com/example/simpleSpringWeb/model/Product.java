package com.example.simpleSpringWeb.model;

// import lombok.AllArgsConstructor;
// import lombok.AllArgsConstructor;
// import lombok.Data;

// @Data
// @AllArgsConstructor
public class Product{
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
