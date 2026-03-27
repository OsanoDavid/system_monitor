package com.sme.manager.service;

import com.sme.manager.model.DetectionResult;
import com.sme.manager.model.NetworkData;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;

@Service
public class SecurityManagerService {
    private final RestTemplate restTemplate = new RestTemplate();

    public void analyzeAndScore(NetworkData networkData, double assetValue) {
        String pythonUrl = "http://127.0.0.1:8000/analyze";
        
        try {
            // 1. Send data to Python Engine
            DetectionResult result = restTemplate.postForObject(pythonUrl, networkData, DetectionResult.class);

            if (result != null && "Anomaly".equals(result.getStatus())) {
                // 2. Risk Calculation: Risk = |Score| * AssetValue 
                // Using Math.abs because Isolation Forest scores are often negative for anomalies
                double calculatedRisk = Math.abs(result.getScore()) * assetValue;
                
                System.out.println("ALERT: Anomaly Detected!");
                System.out.println("Calculated Risk Score: " + calculatedRisk);
                
                // TODO: repository.save(new SecurityAudit(networkData, result, calculatedRisk));
            } else {
                System.out.println("Traffic Analysis: Normal");
            }

        } catch (HttpClientErrorException.BadRequest e) {
            System.err.println("Data Format Error: Check if all JSON keys match Python requirements.");
            System.err.println("Response: " + e.getResponseBodyAsString());
        } catch (Exception e) {
            System.err.println("Connection Error: Is the Python AI server running on port 8000?");
        }
    }
}