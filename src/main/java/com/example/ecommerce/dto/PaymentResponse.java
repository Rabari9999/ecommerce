package com.example.ecommerce.dto;

public class PaymentResponse {
    private String paymentId;
    private String status;
    private double amount;
    public PaymentResponse(){}

    public PaymentResponse(String paymentId , String status , double amount){
        this.paymentId = paymentId;
        this.status = status;
        this.amount = amount;
    }

    //getters and setters

    public String getPaymentId(){return paymentId;}
    public void setPaymentId(String paymentId){this.paymentId = paymentId;}
    public String getStatus(){return status;}
    public void setStatus(String status){this.status = status;}
    public double getAmount(){return amount;}
    public void setAmount(double amount){this.amount = amount;}
}