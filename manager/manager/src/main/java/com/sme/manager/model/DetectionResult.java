package com.sme.manager.model; // This MUST match the folder path

public class DetectionResult {
    private String status;
    private Double score;

    public DetectionResult() {} // Essential for Spring to work

    // Getters and Setters...
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
}
