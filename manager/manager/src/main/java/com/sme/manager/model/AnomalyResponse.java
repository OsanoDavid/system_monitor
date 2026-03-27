package com.sme.manager.model;

public class AnomalyResponse {
    private boolean isAnomaly;
    private double riskScore;
    private String message;

    // Getters and Setters
    public boolean isAnomaly() { return isAnomaly; }
    public void setAnomaly(boolean anomaly) { isAnomaly = anomaly; }
    public double getRiskScore() { return riskScore; }
    public void setRiskScore(double riskScore) { this.riskScore = riskScore; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}