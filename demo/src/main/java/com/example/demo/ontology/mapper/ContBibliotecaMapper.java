package com.example.demo.ontology.mapper;

import com.example.demo.model.ContBiblioteca;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.owlapi.model.*;
import org.springframework.stereotype.Component;

import static com.example.demo.ontology.core.OntologyConstants.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class ContBibliotecaMapper implements OWLIndividualMapper<ContBiblioteca> {

    private final OWLDataFactory dataFactory;
    private final StudentMapper studentMapper;

    private int contIdCounter = 1;

    @Override
    public OWLNamedIndividual mapToIndividual(ContBiblioteca cont, OWLOntology ontology, OWLOntologyManager manager) {
        if (cont == null || cont.getIdStudent() == null) {
            return null;
        }

        int contId = contIdCounter++;

        IRI individualIRI = createIndividualIRI("ContBiblioteca", contId);
        OWLNamedIndividual individual = dataFactory.getOWLNamedIndividual(individualIRI);

        manager.addAxiom(ontology, dataFactory.getOWLDeclarationAxiom(individual));

        OWLClass contClass = dataFactory.getOWLClass(CLASS_CONT_BIBLIOTECA);
        manager.addAxiom(ontology, dataFactory.getOWLClassAssertionAxiom(contClass, individual));

        assignStatusSubclass(cont, individual, ontology, manager);

        addDataProperty(manager, ontology, individual, DATA_ID_CONT, contId);
        addDataProperty(manager, ontology, individual, DATA_ID_STUDENT, cont.getIdStudent());
        if (cont.getStatusCont() != null) {
            addDataProperty(manager, ontology, individual, DATA_STATUS_CONT, cont.getStatusCont());
        }

        if (cont.getIdStudent() != null) {
            OWLNamedIndividual studentInd = studentMapper.getStudentIndividual(cont.getIdStudent());
            if (studentInd != null) {
                OWLObjectProperty areCont = dataFactory.getOWLObjectProperty(PROP_ARE_CONT_BIBLIOTECA);
                manager.addAxiom(ontology, dataFactory.getOWLObjectPropertyAssertionAxiom(
                        areCont, studentInd, individual));
            }
        }

        log.debug("ContBiblioteca mapat: id={}, student={}, status={}",
                contId, cont.getIdStudent(), cont.getStatusCont());

        return individual;
    }

    private void assignStatusSubclass(ContBiblioteca cont, OWLNamedIndividual individual,
                                      OWLOntology ontology, OWLOntologyManager manager) {
        String status = cont.getStatusCont();
        if (status == null) return;

        IRI statusClassIRI = switch (status.toLowerCase()) {
            case "activ" -> CLASS_CONT_ACTIV;
            case "inactiv" -> CLASS_CONT_INACTIV;
            case "suspendat" -> CLASS_CONT_SUSPENDAT;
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

    public void resetCounter() {
        contIdCounter = 1;
    }
}
