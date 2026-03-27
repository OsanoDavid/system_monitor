package com.sme.manager.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import org.jspecify.annotations.Nullable;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "threat_alerts")
public class Alert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String status;
    
    @JsonProperty("anomalyScore")
    private Double anomalyScore;
    
    @JsonProperty("riskScore")
    private Double riskScore; // Used by the Chart.js graph in index.html
    
    private LocalDateTime detectedAt; 

    private String sourceIp;      
    private String location; 
    
    private Double latitude;
    private Double longitude;

    @Column(length = 500)
    private String aiDescription; 

    public Alert() {}

    // Updated Constructor to include riskScore for the graph
    public Alert(String status, Double anomalyScore, Double riskScore, String sourceIp, String location, String aiDescription, LocalDateTime detectedAt, Double latitude, Double longitude) {
        this.status = status;
        this.anomalyScore = anomalyScore;
        this.riskScore = riskScore;
        this.sourceIp = sourceIp;
        this.location = location;
        this.aiDescription = aiDescription;
        this.detectedAt = detectedAt;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    /**
     * Pre-save logic to ensure the Graph always has data
     */
    @PrePersist
    protected void onCreate() {
        if (this.detectedAt == null) {
            this.detectedAt = LocalDateTime.now();
        }
        // Fallback: If riskScore is missing, use anomalyScore so the graph isn't empty
        if (this.riskScore == null && this.anomalyScore != null) {
            this.riskScore = this.anomalyScore;
        }
    }

    // --- GETTERS AND SETTERS (UNCHANGED) ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getDetectedAt() { return detectedAt; }
    public void setDetectedAt(LocalDateTime detectedAt) { this.detectedAt = detectedAt; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public Double getAnomalyScore() { return anomalyScore; }
    public void setAnomalyScore(Double anomalyScore) { this.anomalyScore = anomalyScore; }
    
    public Double getRiskScore() { return riskScore; }
    public void setRiskScore(Double riskScore) { this.riskScore = riskScore; }
    
    public String getSourceIp() { return sourceIp; }
    public void setSourceIp(String sourceIp) { this.sourceIp = sourceIp; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getAiDescription() { return aiDescription; }
    public void setAiDescription(String aiDescription) { this.aiDescription = aiDescription; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    // --- COMPATIBILITY ALIASES ---

    public void setTimestamp(LocalDateTime timestamp) {
        this.detectedAt = timestamp;
    }

    @Nullable
    public LocalDateTime getTimestamp() {
        return this.detectedAt;
    }
}