package com.sme.manager.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "blocked_ips")
public class BlockedIp {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Renamed from ipAddress to sourceIp to match your Thymeleaf template
    private String sourceIp; 
    
    private String location;
    private String reason;
    private LocalDateTime blockedAt;

    public BlockedIp() {}

    public BlockedIp(String sourceIp, String location, String reason, LocalDateTime blockedAt) {
        this.sourceIp = sourceIp;
        this.location = location;
        this.reason = reason;
        this.blockedAt = blockedAt;
    }

    @PrePersist
    protected void onCreate() {
        if (this.blockedAt == null) {
            this.blockedAt = LocalDateTime.now();
        }
    }

    // --- GETTERS AND SETTERS ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSourceIp() { return sourceIp; }
    public void setSourceIp(String sourceIp) { this.sourceIp = sourceIp; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public LocalDateTime getBlockedAt() { return blockedAt; }
    public void setBlockedAt(LocalDateTime blockedAt) { this.blockedAt = blockedAt; }
}