package com.xeno.xenobackend.controller;

import com.xeno.xenobackend.model.Customer;
import com.xeno.xenobackend.repository.CustomerRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository repo;

    public CustomerController(CustomerRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        return ResponseEntity.ok(repo.save(customer));
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return repo.findAll();
    }
}
