package com.xeno.xenobackend.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "campaigns")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Campaign {
    @Id
    private String id;
    private String name;        // e.g. "Win Back Inactive Users"
    private String segmentId;   // reference to Segment
    private Instant createdAt;
    private int audienceSize;
    private int sentCount;
    private int failedCount;
}
