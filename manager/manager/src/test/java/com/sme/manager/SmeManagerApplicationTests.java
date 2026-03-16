package com.sme.manager;

import com.sme.manager.repository.AlertRepository;
import com.sme.manager.model.Alert;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

@SpringBootTest
class SmeManagerApplicationTests {

    @Autowired
    private AlertRepository alertRepository;

    @Test
    void testMariaDBConnection() {
        // Validation: Does the app crash when trying to reach the DB?
        assertDoesNotThrow(() -> alertRepository.count(), "Should connect to MariaDB without errors.");
    }

    @Test
    void testDataIntegrity() {
        // Validation: Is the Python engine actually inserting data?
        List<Alert> alerts = alertRepository.findAll();
        if (!alerts.isEmpty()) {
            assertNotNull(alerts.get(0).getSourceIp(), "IP address field must not be null");
            System.out.println(">>> Data Integrity Pass: Found IP " + alerts.get(0).getSourceIp());
        }
    }
}
