package com.example.ecommerce.dto;

public class AddToCartRequest {
    private String userId;
    private String productId;
    private int quantity;

    public AddToCartRequest(){}

    public AddToCartRequest(String userId , String productId , int quantity){
        this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
    }

    //getters and setters
    public String getUserId(){return userId;}
    public void setUserId(String userId){this.userId = userId;}
    public String getProductId(){return productId;}
    public void setProductId(String productId){this.productId = productId;}
    public int getQuantity(){return quantity;}
    public void setQuantity(int quantity){this.quantity = quantity;}

}