package com.example.ecommerce.dto;

public class OrderItemResponse {
    private String productId;
    private int quantity;
    private double price;

    public OrderItemResponse(){}

    public OrderItemResponse(String productId , int quantity , double price){
        this.productId = productId;
        this.quantity = quantity;
        this.price= price;
    }

    //getters and setters

    public String getProductId(){return productId;}
    public void setProductId(String productId){this.productId = productId;}
    public int getQuantity(){return quantity;}
    public void setQuantity(int quantity){this.quantity = quantity;}
    public double getPrice(){return price;}
    public void setPrice(double price){this.price = price;}
}