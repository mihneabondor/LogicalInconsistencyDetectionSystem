package com.example.demo.ontology.mapper;

import com.example.demo.model.CerereCazare;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.owlapi.model.*;
import org.springframework.stereotype.Component;

import static com.example.demo.ontology.core.OntologyConstants.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class CerereCazareMapper implements OWLIndividualMapper<CerereCazare> {

    private final OWLDataFactory dataFactory;
    private final StudentMapper studentMapper;

    @Override
    public OWLNamedIndividual mapToIndividual(CerereCazare cerere, OWLOntology ontology, OWLOntologyManager manager) {
        if (cerere == null || cerere.getIdCerere() == null) {
            return null;
        }

        IRI individualIRI = createIndividualIRI("CerereCazare", cerere.getIdCerere());
        OWLNamedIndividual individual = dataFactory.getOWLNamedIndividual(individualIRI);

        manager.addAxiom(ontology, dataFactory.getOWLDeclarationAxiom(individual));

        OWLClass cerereClass = dataFactory.getOWLClass(CLASS_CERERE_CAZARE);
        manager.addAxiom(ontology, dataFactory.getOWLClassAssertionAxiom(cerereClass, individual));

        assignStatusSubclass(cerere, individual, ontology, manager);

        addDataProperty(manager, ontology, individual, DATA_ID_CERERE, cerere.getIdCerere());
        addDataProperty(manager, ontology, individual, DATA_ID_STUDENT, cerere.getIdStudent());
        if (cerere.getStatusCerere() != null) {
            addDataProperty(manager, ontology, individual, DATA_STATUS_CERERE, cerere.getStatusCerere());
        }

        if (cerere.getIdStudent() != null) {
            OWLNamedIndividual studentInd = studentMapper.getStudentIndividual(cerere.getIdStudent());
            if (studentInd != null) {
                OWLObjectProperty areCerere = dataFactory.getOWLObjectProperty(PROP_ARE_CERERE_CAZARE);
                manager.addAxiom(ontology, dataFactory.getOWLObjectPropertyAssertionAxiom(
                        areCerere, studentInd, individual));
            }
        }

        log.debug("CerereCazare mapată: id={}, student={}, status={}",
                cerere.getIdCerere(), cerere.getIdStudent(), cerere.getStatusCerere());

        return individual;
    }

    private void assignStatusSubclass(CerereCazare cerere, OWLNamedIndividual individual,
                                      OWLOntology ontology, OWLOntologyManager manager) {
        String status = cerere.getStatusCerere();
        if (status == null) return;

        IRI statusClassIRI = switch (status.toLowerCase()) {
            case "aprobata" -> CLASS_CERERE_APROBATA;
            case "respinsa" -> CLASS_CERERE_RESPINSA;
            case "in_asteptare", "in asteptare" -> CLASS_CERERE_IN_ASTEPTARE;
            default -> null;
        };

        if (statusClassIRI != null) {
            OWLClass statusClass = dataFactory.getOWLClass(statusClassIRI);
            manager.addAxiom(ontology, dataFactory.getOWLClassAssertionAxiom(statusClass, individual));
        }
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
