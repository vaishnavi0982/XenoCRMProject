package com.xeno.xenobackend.service;

import com.xeno.xenobackend.model.*;
import com.xeno.xenobackend.repository.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class CampaignService {

    private final SegmentRepository segmentRepository;
    private final CustomerRepository customerRepository;
    private final CampaignRepository campaignRepository;
    private final CommunicationLogRepository logRepository;
    private final SegmentService segmentService;
    private final Random random = new Random();

    public CampaignService(SegmentRepository segmentRepository,
                           CustomerRepository customerRepository,
                           CampaignRepository campaignRepository,
                           CommunicationLogRepository logRepository,
                           SegmentService segmentService) {
        this.segmentRepository = segmentRepository;
        this.customerRepository = customerRepository;
        this.campaignRepository = campaignRepository;
        this.logRepository = logRepository;
        this.segmentService = segmentService;
    }

    public Campaign createCampaign(String segmentId, String campaignName) {
        Segment segment = segmentRepository.findById(segmentId)
                .orElseThrow(() -> new RuntimeException("Segment not found"));

        // Find matching customers
        List<Customer> audience = segmentService.evaluateRules(segment.getRules());

        Campaign campaign = Campaign.builder()
                .name(campaignName)
                .segmentId(segmentId)
                .createdAt(Instant.now())
                .audienceSize(audience.size())
                .build();

        campaignRepository.save(campaign);

        // Simulate sending messages
        List<CommunicationLog> logs = audience.stream().map(c -> {
            boolean success = random.nextDouble() < 0.9; // 90% success
            String status = success ? "SENT" : "FAILED";

            String message = String.format("Hi %s, here’s 10%% off on your next order!",
                    c.getFirstName());

            return CommunicationLog.builder()
                    .campaignId(campaign.getId())
                    .customerId(c.getCustomerId())
                    .message(message)
                    .status(status)
                    .timestamp(Instant.now())
                    .build();
        }).collect(Collectors.toList());

        logRepository.saveAll(logs);

        // Update campaign stats
        long sentCount = logs.stream().filter(l -> l.getStatus().equals("SENT")).count();
        long failedCount = logs.size() - sentCount;

        campaign.setSentCount((int) sentCount);
        campaign.setFailedCount((int) failedCount);
        campaignRepository.save(campaign);

        return campaign;
    }

    public List<Campaign> getAllCampaigns() {
        return campaignRepository.findAll();
    }

    public List<CommunicationLog> getLogs(String campaignId) {
        return logRepository.findByCampaignId(campaignId);
    }
}
