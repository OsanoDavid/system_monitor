package com.sme.manager.controller;

import com.sme.manager.model.Alert;
import com.sme.manager.model.BlockedIp;
import com.sme.manager.repository.AlertRepository;
import com.sme.manager.repository.BlockedIpRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class DashboardController {

    private final AlertRepository alertRepository;
    private final BlockedIpRepository blockedIpRepository; // Added Repository

    public DashboardController(AlertRepository alertRepository, BlockedIpRepository blockedIpRepository) {
        this.alertRepository = alertRepository;
        this.blockedIpRepository = blockedIpRepository;
    }

    @GetMapping("/")
    public String viewDashboard(Model model) {
        // 1. Fetch active alerts
        List<Alert> allAlerts = alertRepository.findAll();
        
        // 2. Fetch blacklisted history for the new table
        List<BlockedIp> blacklist = blockedIpRepository.findAll();
        
        // 3. Status logic
        long alertCount = alertRepository.count();
        model.addAttribute("status", alertCount > 0 ? "RED" : "GREEN");
        
        // 4. Send all data to index.html
        model.addAttribute("alerts", allAlerts);
        model.addAttribute("blacklist", blacklist);
        
        return "index";
    }

    @PostMapping("/resolve/{id}")
    public String resolveAlert(@PathVariable Long id) {
        alertRepository.deleteById(id);
        return "redirect:/";
    }

    @PostMapping("/block/{id}")
    public String blockIp(@PathVariable Long id) {
        alertRepository.findById(id).ifPresent(alert -> {
            // Save to Blacklist Table before deleting from Alerts
            BlockedIp blocked = new BlockedIp(
                alert.getSourceIp(),
                alert.getLocation(),
                "AI Flagged: " + alert.getAiDescription(),
                LocalDateTime.now()
            );
            blockedIpRepository.save(blocked);
            
            // Now remove from active threats
            alertRepository.deleteById(id);
            System.err.println(">>> SECURITY: IP " + alert.getSourceIp() + " moved to Blacklist.");
        });
        return "redirect:/";
    }

    // --- NEW: UNBLOCK ACTION ---
    @PostMapping("/unblock/{id}")
    public String unblockIp(@PathVariable Long id) {
        blockedIpRepository.deleteById(id);
        System.out.println(">>> ADMIN: IP unblocked and removed from Blacklist.");
        return "redirect:/";
    }
}