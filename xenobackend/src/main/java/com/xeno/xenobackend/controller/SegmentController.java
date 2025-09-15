package com.xeno.xenobackend.controller;

import com.xeno.xenobackend.model.Customer;
import com.xeno.xenobackend.model.Segment;
import com.xeno.xenobackend.repository.SegmentRepository;
import com.xeno.xenobackend.service.SegmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/segments")
public class SegmentController {

    private final SegmentRepository repo;
    private final SegmentService service;

    public SegmentController(SegmentRepository repo, SegmentService service) {
        this.repo = repo;
        this.service = service;
    }

    @PostMapping("/preview")
    public ResponseEntity<List<Customer>> previewSegment(@RequestBody List<String> rules) {
        return ResponseEntity.ok(service.evaluateRules(rules));
    }

    @PostMapping
    public ResponseEntity<Segment> saveSegment(@RequestBody Segment segment) {
        segment.setCreatedAt(Instant.now());
        return ResponseEntity.ok(repo.save(segment));
    }

    @GetMapping
    public List<Segment> getAllSegments() {
        return repo.findAll();
    }
}
