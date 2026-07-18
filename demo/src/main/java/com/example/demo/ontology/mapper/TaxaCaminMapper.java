package com.example.demo.ontology.mapper;

import com.example.demo.model.TaxaCamin;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.owlapi.model.*;
import org.springframework.stereotype.Component;

import static com.example.demo.ontology.core.OntologyConstants.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class TaxaCaminMapper implements OWLIndividualMapper<TaxaCamin> {

    private final OWLDataFactory dataFactory;
    private final StudentMapper studentMapper;

    @Override
    public OWLNamedIndividual mapToIndividual(TaxaCamin taxa, OWLOntology ontology, OWLOntologyManager manager) {
        if (taxa == null || taxa.getIdTaxa() == null) {
            return null;
        }

        IRI individualIRI = createIndividualIRI("TaxaCamin", taxa.getIdTaxa());
        OWLNamedIndividual individual = dataFactory.getOWLNamedIndividual(individualIRI);

        manager.addAxiom(ontology, dataFactory.getOWLDeclarationAxiom(individual));

        OWLClass taxaClass = dataFactory.getOWLClass(CLASS_TAXA_CAMIN);
        manager.addAxiom(ontology, dataFactory.getOWLClassAssertionAxiom(taxaClass, individual));

        addDataProperty(manager, ontology, individual, DATA_ID_TAXA, taxa.getIdTaxa());
        addDataProperty(manager, ontology, individual, DATA_ID_STUDENT, taxa.getIdStudent());

        if (taxa.getSumaRestanta() != null) {
            addDataProperty(manager, ontology, individual, DATA_SUMA_RESTANTA, taxa.getSumaRestanta());
        }

        boolean areRestanta = taxa.getSumaRestanta() != null && taxa.getSumaRestanta() > 0;
        OWLDataProperty propRestanta = dataFactory.getOWLDataProperty(DATA_ARE_RESTANTA);
        manager.addAxiom(ontology, dataFactory.getOWLDataPropertyAssertionAxiom(
                propRestanta, individual, dataFactory.getOWLLiteral(areRestanta)));

        if (taxa.getIdStudent() != null) {
            OWLNamedIndividual studentInd = studentMapper.getStudentIndividual(taxa.getIdStudent());
            if (studentInd != null) {
                OWLObjectProperty areTaxa = dataFactory.getOWLObjectProperty(PROP_ARE_TAXA_CAMIN);
                manager.addAxiom(ontology, dataFactory.getOWLObjectPropertyAssertionAxiom(
                        areTaxa, studentInd, individual));
            }
        }

        log.debug("TaxaCamin mapată: id={}, student={}, restanță={}",
                taxa.getIdTaxa(), taxa.getIdStudent(), areRestanta);

        return individual;
    }

    private void addDataProperty(OWLOntologyManager manager, OWLOntology ontology,
                                 OWLNamedIndividual individual, IRI propertyIRI, Object value) {
        if (value == null) return;
        OWLDataProperty property = dataFactory.getOWLDataProperty(propertyIRI);
        OWLLiteral literal;
        if (value instanceof Integer i) literal = dataFactory.getOWLLiteral(i);
        else if (value instanceof Double d) literal = dataFactory.getOWLLiteral(d);
        else literal = dataFactory.getOWLLiteral(value.toString());
        manager.addAxiom(ontology, dataFactory.getOWLDataPropertyAssertionAxiom(property, individual, literal));
    }
}
