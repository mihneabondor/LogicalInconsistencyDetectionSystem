package com.example.demo.config;

import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.OWLDataFactory;
import org.semanticweb.owlapi.model.OWLOntologyManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OntologyConfig {

    @Bean
    public OWLOntologyManager owlOntologyManager() {
        return OWLManager.createOWLOntologyManager();
    }

    @Bean
    public OWLDataFactory owlDataFactory(OWLOntologyManager ontologyManager) {
        return ontologyManager.getOWLDataFactory();
    }
}
