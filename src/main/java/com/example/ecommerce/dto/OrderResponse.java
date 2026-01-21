package com.example.ecommerce.dto;

import java.util.List;

public class OrderResponse {
    private String orderId;
    private double totalAmount;
    private String status;
    private List<OrderItemResponse> items;

    public OrderResponse(){}

    public OrderResponse(String orderId , double totalAmount , String status){
        this.orderId = orderId;
        this.totalAmount = totalAmount;
        this.status = status;
    }
    //getters and setters

    public String getOrderId(){return orderId;}
    public void setOrderId(String orderId){this.orderId = orderId;}
    public double getTotalAmount(){return totalAmount;}
    public void setTotalAmount(double totalAmount){this.totalAmount = totalAmount;}
    public String getStatus(){return status;}
    public void setStatus(String status){this.status = status;}
    public List<OrderItemResponse> getItems(){return items;}
    public void setItems(List<OrderItemResponse> items){this.items = items;}
}