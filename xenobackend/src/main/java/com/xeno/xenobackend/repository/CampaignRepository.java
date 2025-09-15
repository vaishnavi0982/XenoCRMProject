package com.xeno.xenobackend.repository;

import com.xeno.xenobackend.model.Campaign;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CampaignRepository extends MongoRepository<Campaign, String> {
}
