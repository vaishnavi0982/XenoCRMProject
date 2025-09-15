package com.xeno.xenobackend.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Document(collection = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {
    @Id
    private String id;
    private String customerId;
    private String firstName;
    private String lastName;
    private String email;
    private Double totalSpend;
    private Instant lastOrderAt;
    private Integer visits;
    private List<String> tags;
}
