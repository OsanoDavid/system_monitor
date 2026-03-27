package com.sme.manager.controller;

import com.sme.manager.model.Alert;
import com.sme.manager.model.BlockedIp;
import com.sme.manager.model.NetworkData;
import com.sme.manager.repository.AlertRepository;
import com.sme.manager.repository.BlockedIpRepository;
import com.sme.manager.service.SecurityManagerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class DashboardController {

    private final AlertRepository alertRepository;
    private final BlockedIpRepository blockedIpRepository;
    private final SecurityManagerService securityService;

    public DashboardController(AlertRepository alertRepository, 
                               BlockedIpRepository blockedIpRepository, 
                               SecurityManagerService securityService) {
        this.alertRepository = alertRepository;
        this.blockedIpRepository = blockedIpRepository;
        this.securityService = securityService;
    }

    @GetMapping("/")
    public String viewDashboard(Model model) {
        // Fetch all alerts and sort them by detection time (Oldest to Newest for the Graph)
        List<Alert> allAlerts = alertRepository.findAll().stream()
                .sorted(Comparator.comparing(Alert::getDetectedAt))
                .collect(Collectors.toList());
        
        List<BlockedIp> blacklist = blockedIpRepository.findAll();
        
        // Count only non-resolved threats to determine the "RED/GREEN" system status
        long activeAlertsCount = allAlerts.stream()
                .filter(a -> !"RESOLVED".equalsIgnoreCase(a.getStatus()))
                .count();
        
        model.addAttribute("status", activeAlertsCount > 0 ? "RED" : "GREEN");
        
        // Pass the sorted list to the UI (The JavaScript in index.html will slice the last 10 for the graph)
        model.addAttribute("alerts", allAlerts);
        model.addAttribute("blacklist", blacklist);
        
        // Server Time for the "Last Sync" label
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy | HH:mm:ss");
        model.addAttribute("serverTime", LocalDateTime.now().format(formatter));
        
        return "index";
    }

    @PostMapping("/resolve/{id}")
    public String resolveAlert(@PathVariable Long id) {
        alertRepository.findById(id).ifPresent(alert -> {
            alert.setStatus("RESOLVED");
            alertRepository.save(alert);
        });
        return "redirect:/";
    }

    @PostMapping("/unblock/{id}")
    public String unblockIp(@PathVariable Long id) {
        blockedIpRepository.deleteById(id);
        return "redirect:/";
    }

    @PostMapping("/test-scan")
    public String triggerManualScan() {
        try {
            // Simulated network packet for the AI Analysis
            NetworkData testPacket = new NetworkData();
            testPacket.setSourceIp("192.168.1." + (int)(Math.random() * 255)); // Randomize IP for visual variety
            testPacket.setDestinationPort(443);
            testPacket.setFlowDuration(12000);
            testPacket.setTotalFwdPackets(500); 
            testPacket.setTotalBackwardPackets(450);
            testPacket.setFlowBytesPerSec(95000.0);
            testPacket.setFlowPacketsPerSec(120.0);

            if (securityService != null) {
                // Higher threshold for manual scans to ensure they occasionally trigger "RED" alerts
                securityService.analyzeAndScore(testPacket, 500000.0);
                System.out.println(">>> Manual Security Scan Triggered Successfully");
            }

        } catch (Exception e) {
            System.err.println("CRITICAL ERROR DURING SCAN: " + e.getMessage());
            e.printStackTrace();
        }
        
        return "redirect:/";
    }
}