package com.xeno.xenobackend.repository;

import com.xeno.xenobackend.model.Segment;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SegmentRepository extends MongoRepository<Segment, String> {
}
