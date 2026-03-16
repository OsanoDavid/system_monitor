package com.sme.manager.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "threat_alerts")
public class Alert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String status;
    private Double anomalyScore;
    private Double riskScore;
    private LocalDateTime timestamp;

    // --- NEW FIELDS FOR PHASE 5 REQUIREMENTS ---
    private String sourceIp;      
    private String location; // <--- NEW FIELD FOR KISUMU, ETC.
    
    @Column(length = 500)
    private String aiDescription; 

    // Default Constructor (Required by JPA)
    public Alert() {}

    // Updated Constructor to include Location
    public Alert(String status, Double anomalyScore, String sourceIp, String location, String aiDescription, LocalDateTime timestamp) {
        this.status = status;
        this.anomalyScore = anomalyScore;
        this.sourceIp = sourceIp;
        this.location = location; // Initialize location
        this.aiDescription = aiDescription;
        this.timestamp = timestamp;
    }

    // --- GETTERS/SETTERS ---
    public Long getId() { return id; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Double getAnomalyScore() { return anomalyScore; }
    public void setAnomalyScore(Double anomalyScore) { this.anomalyScore = anomalyScore; }
    public Double getRiskScore() { return riskScore; }
    public void setRiskScore(Double riskScore) { this.riskScore = riskScore; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public String getSourceIp() { return sourceIp; }
    public void setSourceIp(String sourceIp) { this.sourceIp = sourceIp; }
    
    // NEW GETTER/SETTER FOR LOCATION
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getAiDescription() { return aiDescription; }
    public void setAiDescription(String aiDescription) { this.aiDescription = aiDescription; }
}