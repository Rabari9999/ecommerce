package com.example.ecommerce.controller;

import com.example.ecommerce.dto.PaymentWebhook;
import com.example.ecommerce.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/webhooks/payment")
public class WebhookController {

    private final OrderService orderService;

    public WebhookController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public void handlePaymentWebhook(@RequestBody PaymentWebhook dto) {

        if ("SUCCESS".equalsIgnoreCase(dto.getStatus())) {
            orderService.updateOrderStatus(dto.getOrderId(), "PAID");
        } else {
            orderService.updateOrderStatus(dto.getOrderId(), "FAILED");
        }
    }
}