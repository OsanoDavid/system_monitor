package com.sme.manager.controller;

import com.sme.manager.model.Alert;
import com.sme.manager.model.BlockedIp;
import com.sme.manager.repository.AlertRepository;
import com.sme.manager.repository.BlockedIpRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@RestController // No more @Controller - this is now a pure API
@RequestMapping("/api/ai")
public class AIReportController {

    @Autowired
    private AlertRepository alertRepository;

    @Autowired
    private BlockedIpRepository blockedIpRepository;

    /**
     * AI DATA INGESTION ENDPOINT
     * Your Python AI script should POST JSON to: http://localhost:8080/api/ai/report
     */
    @PostMapping("/report")
    public ResponseEntity<String> receiveReport(@RequestBody Alert alert) {
        try {
            // Set timestamp if missing
            if (alert.getDetectedAt() == null) {
                alert.setDetectedAt(LocalDateTime.now());
            }

            // --- AUTONOMOUS MITIGATION LOGIC ---
            // If risk is high, we don't wait for a human—we block now.
            if (alert.getRiskScore() != null && alert.getRiskScore() > 0.7) {
                BlockedIp blocked = new BlockedIp();
                blocked.setSourceIp(alert.getSourceIp());
                blocked.setReason("AI AUTO-BLOCK: " + alert.getAiDescription());
                blocked.setBlockedAt(LocalDateTime.now());
                
                blockedIpRepository.save(blocked);
                
                // Set status so index.html shows "AUTO-BLOCKED" badge
                alert.setStatus("BLOCKED"); 
                System.out.println(">>> AI NODE: Autonomous Block executed for IP " + alert.getSourceIp());
            } else {
                alert.setStatus("ACTIVE");
            }

            alertRepository.save(alert);
            return ResponseEntity.ok("AI Threat Intelligence Synced successfully.");
            
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Sync Error: " + e.getMessage());
        }
    }
}