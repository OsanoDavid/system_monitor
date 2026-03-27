package com.sme.manager;

import com.sme.manager.model.Alert;
import com.sme.manager.repository.AlertRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@SpringBootApplication
public class ManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ManagerApplication.class, args);
    }

    @Bean
    public CommandLineRunner demoData(AlertRepository repository) {
        return (args) -> {
            // Check if database is empty to prevent creating duplicate rows every restart
            if (repository.count() == 0) {
                
                LocalDateTime now = LocalDateTime.now();

                // 1. Local Attack from Kisumu - Medium Risk (Graph Point 1)
                repository.save(new Alert(
                    "MONITORING", 0.45, 0.45, "192.168.10.5", "Kisumu, KE", 
                    "Unusual internal login attempt", now.minusMinutes(30), -0.0917, 34.7680
                ));

                // 2. External Attack from Moscow - High Risk (Graph Point 2 - Spike)
                repository.save(new Alert(
                    "AUTO-BLOCKED", 0.88, 0.88, "95.161.22.4", "Moscow, RU", 
                    "Brute force SSH attempt detected", now.minusMinutes(20), 55.7558, 37.6173
                ));

                // 3. External Attack from Beijing - Critical Risk (Graph Point 3 - Peak)
                repository.save(new Alert(
                    "AUTO-BLOCKED", 0.95, 0.95, "103.23.100.1", "Beijing, CN", 
                    "SQL Injection pattern matched", now.minusMinutes(10), 39.9042, 116.4074
                ));

                // 4. Recent Scan - Low Risk (Graph Point 4 - Drop)
                repository.save(new Alert(
                    "RESOLVED", 0.12, 0.12, "192.168.1.1", "Local Network", 
                    "Standard system health check", now.minusMinutes(5), -0.6773, 34.7796
                ));

                // Logging the startup time for the project console
                String startupTime = now.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
                System.out.println("==========================================================");
                System.out.println("SME SECURITY NODE: ONLINE at " + startupTime);
                System.out.println("GRAPH DATA: Initialized with varied risk scores for visualization.");
                System.out.println("STATUS: MariaDB initialized with Kisumu & Global data.");
                System.out.println("==========================================================");
            }
        };
    }
}