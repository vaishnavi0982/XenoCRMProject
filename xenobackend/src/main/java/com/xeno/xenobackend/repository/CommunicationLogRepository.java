package com.xeno.xenobackend.repository;

import com.xeno.xenobackend.model.CommunicationLog;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CommunicationLogRepository extends MongoRepository<CommunicationLog, String> {
    List<CommunicationLog> findByCampaignId(String campaignId);
}
