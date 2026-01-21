package com.example.ecommerce.dto;

public class PaymentWebhook {

    private String orderId;
    private String status;

    public PaymentWebhook() {}

    public PaymentWebhook(String orderId, String status) {
        this.orderId = orderId;
        this.status = status;
    }

    //getters and setters

    public String getOrderId() {
        return orderId;
    }
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}