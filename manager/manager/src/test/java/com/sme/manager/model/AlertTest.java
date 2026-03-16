package com.sme.manager.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class AlertTest {

    @Test
    void gettersAndSettersShouldWork() {
        Alert alert = new Alert();

        LocalDateTime now = LocalDateTime.now();
        alert.setTimestamp(now);
        alert.setStatus("Anomaly");
        alert.setAnomalyScore(5.5);
        alert.setRiskScore(7.7);

        assertEquals(now, alert.getTimestamp());
        assertEquals("Anomaly", alert.getStatus());
        assertEquals(5.5, alert.getAnomalyScore());
        assertEquals(7.7, alert.getRiskScore());
    }
}
