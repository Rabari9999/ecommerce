package com.example.ecommerce.service;

import com.example.ecommerce.dto.PaymentRequest;
import com.example.ecommerce.dto.PaymentResponse;
import com.example.ecommerce.model.Payment;
import com.example.ecommerce.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepo;
    private final OrderService orderService;

    public PaymentService(PaymentRepository paymentRepo,
                          OrderService orderService) {
        this.paymentRepo = paymentRepo;
        this.orderService = orderService;
    }

    public PaymentResponse createPayment(PaymentRequest dto) {

        Payment payment = new Payment();
        payment.setOrderId(dto.getOrderId());
        payment.setAmount(dto.getAmount());
        payment.setStatus("PENDING");
        payment.setPaymentId(UUID.randomUUID().toString());
        payment.setCreatedAt(Instant.now());

        paymentRepo.save(payment);

        new Thread(() -> {
            try {
                Thread.sleep(3000);
                payment.setStatus("SUCCESS");
                paymentRepo.save(payment);
                orderService.updateOrderStatus(dto.getOrderId(), "PAID");
            } catch (InterruptedException ignored) {
            }
        }).start();

        PaymentResponse response = new PaymentResponse();
        response.setPaymentId(payment.getPaymentId());
        response.setAmount(payment.getAmount());
        response.setStatus(payment.getStatus());

        return response;
    }
}
