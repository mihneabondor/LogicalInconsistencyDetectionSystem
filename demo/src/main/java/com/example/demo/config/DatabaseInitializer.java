package com.example.demo.config;

import com.example.demo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
@RequiredArgsConstructor
public class DatabaseInitializer {

    private final MongoTemplate mongoTemplate;

    @Bean
    public CommandLineRunner initDatabase(
            StudentRepository studentRepository,
            StudentAuditRepository studentAuditRepository,
            ContBibliotecaRepository contBibliotecaRepository,
            ImprumutBibliotecaRepository imprumutBibliotecaRepository,
            CameraRepository cameraRepository,
            CazareRepository cazareRepository,
            CerereCazareRepository cerereCazareRepository,
            TaxaCaminRepository taxaCaminRepository,
            BursaRepository bursaRepository
    ) {
        return args -> {
            if (!mongoTemplate.collectionExists("studenti")) {
                mongoTemplate.createCollection("studenti");
            }
            if (!mongoTemplate.collectionExists("studenti_audit")) {
                mongoTemplate.createCollection("studenti_audit");
            }
            if (!mongoTemplate.collectionExists("conturi_biblioteca")) {
                mongoTemplate.createCollection("conturi_biblioteca");
            }
            if (!mongoTemplate.collectionExists("imprumuturi_biblioteca")) {
                mongoTemplate.createCollection("imprumuturi_biblioteca");
            }
            if (!mongoTemplate.collectionExists("camere")) {
                mongoTemplate.createCollection("camere");
            }
            if (!mongoTemplate.collectionExists("cazari")) {
                mongoTemplate.createCollection("cazari");
            }
            if (!mongoTemplate.collectionExists("cereri_cazare")) {
                mongoTemplate.createCollection("cereri_cazare");
            }
            if (!mongoTemplate.collectionExists("taxe_camin")) {
                mongoTemplate.createCollection("taxe_camin");
            }
            if (!mongoTemplate.collectionExists("burse")) {
                mongoTemplate.createCollection("burse");
            }
        };
    }
}
