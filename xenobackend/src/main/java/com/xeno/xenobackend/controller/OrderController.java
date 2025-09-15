package com.xeno.xenobackend.controller;

import com.xeno.xenobackend.model.Order;
import com.xeno.xenobackend.repository.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository repo;

    public OrderController(OrderRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {
        if (order.getCreatedAt() == null) {
            order.setCreatedAt(Instant.now());
        }
        return ResponseEntity.ok(repo.save(order));
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return repo.findAll();
    }

    @GetMapping("/customer/{customerId}")
    public List<Order> getOrdersByCustomer(@PathVariable String customerId) {
        return repo.findByCustomerId(customerId);
    }
}
