package com.sme.manager.model;

public class DetectionResult {
    private String status;
    private Double score;

    public DetectionResult() {}

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
}