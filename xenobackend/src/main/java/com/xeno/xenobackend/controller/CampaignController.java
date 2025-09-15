package com.xeno.xenobackend.controller;

import com.xeno.xenobackend.model.Campaign;
import com.xeno.xenobackend.model.CommunicationLog;
import com.xeno.xenobackend.service.CampaignService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/campaigns")
public class CampaignController {

    private final CampaignService service;

    public CampaignController(CampaignService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Campaign> createCampaign(
            @RequestParam String segmentId,
            @RequestParam String name) {
        return ResponseEntity.ok(service.createCampaign(segmentId, name));
    }

    @GetMapping
    public List<Campaign> getAllCampaigns() {
        return service.getAllCampaigns();
    }

    @GetMapping("/{id}/logs")
    public List<CommunicationLog> getLogs(@PathVariable String id) {
        return service.getLogs(id);
    }
}
