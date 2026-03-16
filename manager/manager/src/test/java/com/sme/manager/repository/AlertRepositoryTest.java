package com.sme.manager.repository;

import com.sme.manager.model.Alert;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
// NEW IMPORT PATH FOR SPRING BOOT 4.0.3
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class AlertRepositoryTest {

    @Autowired
    private AlertRepository alertRepository;

    @Test
    void saveAndFindById() {
        Alert alert = new Alert();
        alert.setStatus("Anomaly");
        alert.setAnomalyScore(1.23);
        alert.setRiskScore(4.56);
        alert.setTimestamp(java.time.LocalDateTime.now());

        Alert saved = alertRepository.save(alert);

        Optional<Alert> found = alertRepository.findById(saved.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getStatus()).isEqualTo("Anomaly");
        assertThat(found.get().getAnomalyScore()).isEqualTo(1.23);
        assertThat(found.get().getRiskScore()).isEqualTo(4.56);
    }
}