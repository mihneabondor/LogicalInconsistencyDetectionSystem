package com.example.demo.ontology.mapper;

import com.example.demo.model.Cazare;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.owlapi.model.*;
import org.springframework.stereotype.Component;

import static com.example.demo.ontology.core.OntologyConstants.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class CazareMapper implements OWLIndividualMapper<Cazare> {

    private final OWLDataFactory dataFactory;
    private final StudentMapper studentMapper;

    @Override
    public OWLNamedIndividual mapToIndividual(Cazare cazare, OWLOntology ontology, OWLOntologyManager manager) {
        if (cazare == null || cazare.getIdCazare() == null) {
            return null;
        }

        IRI individualIRI = createIndividualIRI("Cazare", cazare.getIdCazare());
        OWLNamedIndividual individual = dataFactory.getOWLNamedIndividual(individualIRI);

        manager.addAxiom(ontology, dataFactory.getOWLDeclarationAxiom(individual));

        OWLClass cazareClass = dataFactory.getOWLClass(CLASS_CAZARE);
        manager.addAxiom(ontology, dataFactory.getOWLClassAssertionAxiom(cazareClass, individual));

        addDataProperty(manager, ontology, individual, DATA_ID_CAZARE, cazare.getIdCazare());
        addDataProperty(manager, ontology, individual, DATA_ID_STUDENT, cazare.getIdStudent());
        addDataProperty(manager, ontology, individual, DATA_ID_CAMERA, cazare.getIdCamera());
        if (cazare.getDiscount() != null) {
            addDataProperty(manager, ontology, individual, DATA_DISCOUNT, cazare.getDiscount());
        }

        if (cazare.getIdStudent() != null) {
            OWLNamedIndividual studentInd = studentMapper.getStudentIndividual(cazare.getIdStudent());
            if (studentInd != null) {
                OWLObjectProperty areCazare = dataFactory.getOWLObjectProperty(PROP_ARE_CAZARE);
                manager.addAxiom(ontology, dataFactory.getOWLObjectPropertyAssertionAxiom(
                        areCazare, studentInd, individual));
            }
        }

        log.debug("Cazare mapată: id={}, student={}, camera={}",
                cazare.getIdCazare(), cazare.getIdStudent(), cazare.getIdCamera());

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
