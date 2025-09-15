package com.xeno.xenobackend.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {
    @Id
    private String id;

    private String orderId;        // Unique order reference
    private String customerId;     // Links to Customer.customerId
    private Double amount;         // Order value
    private Instant createdAt;     // Timestamp
}
