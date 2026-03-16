package com.sme.manager.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "blocked_ips")
public class BlockedIp {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Thymeleaf is looking for this!

    private String ipAddress;
    private String location;
    private String reason;
    private LocalDateTime blockedAt;

    public BlockedIp() {}

    public BlockedIp(String ipAddress, String location, String reason, LocalDateTime blockedAt) {
        this.ipAddress = ipAddress;
        this.location = location;
        this.reason = reason;
        this.blockedAt = blockedAt;
    }

    // --- CRITICAL: ADD THESE GETTERS ---
    public Long getId() {
        return id;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public String getLocation() {
        return location;
    }

    public String getReason() {
        return reason;
    }

    public LocalDateTime getBlockedAt() {
        return blockedAt;
    }

    // Setters (Optional but recommended)
    public void setId(Long id) { this.id = id; }
}