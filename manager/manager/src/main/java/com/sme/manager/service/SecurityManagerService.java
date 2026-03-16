package com.sme.manager.service;

import com.sme.manager.model.DetectionResult;
/*import com.sme.manager.model.NetworkLog;*/
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class SecurityManagerService {
    private final RestTemplate restTemplate = new RestTemplate();

    public void analyzeAndScore(Object networkData, double assetValue) {
        String pythonUrl = "http://127.0.0.1:5000/analyze";
        
        // 1. Send data to Python Engine
        DetectionResult result = restTemplate.postForObject(pythonUrl, networkData, DetectionResult.class);

        // 2. Apply Formula: Risk = AnomalyScore * AssetValue
        if ("Anomaly".equals(result.getStatus())) {
            double calculatedRisk = result.getScore() * assetValue;
            
            // 3. Save to DB logic goes here using a Repository
            System.out.println("High Risk Detected: " + calculatedRisk);
        }
    }
}
