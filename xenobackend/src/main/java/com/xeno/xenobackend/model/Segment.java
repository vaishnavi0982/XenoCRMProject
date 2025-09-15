package com.xeno.xenobackend.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Document(collection = "segments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Segment {
    @Id
    private String id;
    private String name;                  // e.g. "High Spenders"
    private List<String> rules;           // store rules as strings for now (e.g. "spend>10000")
    private Instant createdAt;
}
