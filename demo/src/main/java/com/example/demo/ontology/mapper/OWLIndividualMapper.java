package com.example.demo.ontology.mapper;

import org.semanticweb.owlapi.model.OWLNamedIndividual;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyManager;

import java.util.List;
import java.util.Set;

public interface OWLIndividualMapper<T> {

    OWLNamedIndividual mapToIndividual(T entity, OWLOntology ontology, OWLOntologyManager manager);

    default Set<OWLNamedIndividual> mapAll(List<T> entities, OWLOntology ontology, OWLOntologyManager manager) {
        java.util.Set<OWLNamedIndividual> individuals = new java.util.HashSet<>();
        for (T entity : entities) {
            OWLNamedIndividual individual = mapToIndividual(entity, ontology, manager);
            if (individual != null) {
                individuals.add(individual);
            }
        }
        return individuals;
    }

    default void createRelationships(OWLOntology ontology, OWLOntologyManager manager) {
    }

    default List<String> detectMapperLevelInconsistencies() {
        return java.util.Collections.emptyList();
    }
}
