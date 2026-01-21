package com.example.ecommerce.dto;

public class CartItemResponse {
    private String productId;
    private int quantity;
    private String productName;
    private double price;

    public CartItemResponse(){}

    public CartItemResponse(String productId , int quantity , String productName , double price){
        this.productId = productId;
        this.quantity = quantity;
        this.productName = productName;
        this.price = price;
    }

    //getters and setters

    public String getProductId(){return productId;}
    public void setProductId(String productId){this.productId = productId;}
    public int getQuantity(){return quantity;}
    public void setQuantity(int quantity){this.quantity = quantity;}
    public String getProductName(){return productName;}
    public void setProductName(String productName){this.productName = productName;}
    public double getPrice(){return price;}
    public void setPrice(double price){this.price = price;}
}