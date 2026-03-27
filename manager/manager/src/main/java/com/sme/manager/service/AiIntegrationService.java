package com.sme.manager.service;


import com.sme.manager.model.AnomalyResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AiIntegrationService {

    private final RestTemplate restTemplate = new RestTemplate();

    public void checkBankActivity(Object data) {
        // Pointing to your Python Bank System API
        String pythonUrl = "http://127.0.0.1:8000/analyze"; 

        try {
            AnomalyResponse response = restTemplate.postForObject(pythonUrl, data, AnomalyResponse.class);

            if (response != null && response.isAnomaly()) {
                System.out.println("ALERT: Anomaly Detected! Score: " + response.getRiskScore());
                // This is where you would call your AlertRepository to save to MariaDB
            }
        } catch (Exception e) {
            System.err.println("Communication Error: " + e.getMessage());
        }
    }
}