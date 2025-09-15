package com.xeno.xenobackend.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "communication_log")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommunicationLog {
    @Id
    private String id;
    private String campaignId;
    private String customerId;
    private String message;
    private String status;    // "SENT" or "FAILED"
    private Instant timestamp;
}
