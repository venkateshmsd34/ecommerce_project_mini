package com.example.paymentservice.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.paymentservice.dto.OrderDTO;
import com.example.paymentservice.dto.PaymentResponse;
import com.example.paymentservice.dto.ProductDTO;
import com.example.paymentservice.dto.UserDTO;
import com.example.paymentservice.model.Payment;
import com.example.paymentservice.repository.PaymentRepository;

@Service
public class PaymentService {

    private final PaymentRepository repo;
    private final WebClient gateway;

    public PaymentService(PaymentRepository repo, WebClient.Builder builder) {
        this.repo = repo;
        this.gateway = builder.baseUrl("http://localhost:8085").build();
    }

    public Payment savePayment(Payment payment) {
        payment.setPaymentDate(LocalDateTime.now());
        return repo.save(payment);
    }

    public PaymentResponse getPayment(Long id) {
        Payment p = repo.findById(id).orElseThrow(() -> new RuntimeException("Payment not found"));

        // fetch user
        UserDTO user = safeGet("/users/{id}", p.getUserId(), UserDTO.class);

        // fetch order
        OrderDTO order = safeGet("/orders/{id}", p.getOrderId(), OrderDTO.class);

        // enrich order with product
        if (order != null && order.getProductId() != null) {
            ProductDTO product = safeGet("/products/{id}", order.getProductId(), ProductDTO.class);
            if (product != null) {
                order.setProductName(product.getName());
                order.setPrice(product.getPrice());
            }
        }

        PaymentResponse resp = new PaymentResponse();
        resp.setId(p.getId());
        resp.setAmount(p.getAmount());
        resp.setStatus(p.getStatus());
        resp.setPaymentDate(p.getPaymentDate().toString());
        resp.setUser(user);
        resp.setOrder(order);

        return resp;
    }

    public List<PaymentResponse> getAllPayments() {
        return repo.findAll().stream().map(p -> {
            UserDTO user = safeGet("/users/{id}", p.getUserId(), UserDTO.class);
            OrderDTO order = safeGet("/orders/{id}", p.getOrderId(), OrderDTO.class);

            if (order != null && order.getProductId() != null) {
                ProductDTO product = safeGet("/products/{id}", order.getProductId(), ProductDTO.class);
                if (product != null) {
                    order.setProductName(product.getName());
                    order.setPrice(product.getPrice());
                }
            }

            PaymentResponse resp = new PaymentResponse();
            resp.setId(p.getId());
            resp.setAmount(p.getAmount());
            resp.setStatus(p.getStatus());
            resp.setPaymentDate(p.getPaymentDate().toString());
            resp.setUser(user);
            resp.setOrder(order);

            return resp;
        }).collect(Collectors.toList());
    }

    private <T> T safeGet(String uri, Long id, Class<T> clazz) {
        try {
            return gateway.get().uri(uri, id).retrieve().bodyToMono(clazz).block();
        } catch (Exception e) {
            return null; 
        }
    }
}
