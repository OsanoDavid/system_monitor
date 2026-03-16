package com.sme.manager;

import com.sme.manager.model.Alert;
import com.sme.manager.repository.AlertRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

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
                
                // 1. Local Attack from Kisumu
                repository.save(new Alert(
                    "CRITICAL", 
                    0.92, 
                    "192.168.1.45", 
                    "Kisumu, Kenya", 
                    "AI identified a SQL Injection attempt on the admin portal from a local network in Kisumu.", 
                    LocalDateTime.now()
                ));

                // 2. External Attack from Moscow
                repository.save(new Alert(
                    "WARNING", 
                    0.78, 
                    "45.33.22.11", 
                    "Moscow, Russia", 
                    "AI flagged suspicious SSH brute-force patterns originating from a known proxy.", 
                    LocalDateTime.now().minusHours(1)
                ));

                // 3. External Attack from Beijing
                repository.save(new Alert(
                    "CRITICAL", 
                    0.95, 
                    "103.22.10.5", 
                    "Beijing, China", 
                    "Advanced Persistent Threat (APT) signature detected targeting internal file servers.", 
                    LocalDateTime.now().minusMinutes(30)
                ));

                System.out.println("--- PHASE 5: MariaDB initialized with Kisumu and International threat data ---");
            }
        };
    }
}