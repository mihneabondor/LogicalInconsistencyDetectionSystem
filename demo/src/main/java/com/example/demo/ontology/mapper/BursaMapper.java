package com.example.demo.ontology.mapper;

import com.example.demo.model.Bursa;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.owlapi.model.*;
import org.springframework.stereotype.Component;

import static com.example.demo.ontology.core.OntologyConstants.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class BursaMapper implements OWLIndividualMapper<Bursa> {

    private final OWLDataFactory dataFactory;
    private final StudentMapper studentMapper;

    @Override
    public OWLNamedIndividual mapToIndividual(Bursa bursa, OWLOntology ontology, OWLOntologyManager manager) {
        if (bursa == null || bursa.getIdBursa() == null) {
            return null;
        }

        IRI individualIRI = createIndividualIRI("Bursa", bursa.getIdBursa());
        OWLNamedIndividual individual = dataFactory.getOWLNamedIndividual(individualIRI);

        manager.addAxiom(ontology, dataFactory.getOWLDeclarationAxiom(individual));

        OWLClass bursaClass = dataFactory.getOWLClass(CLASS_BURSA);
        manager.addAxiom(ontology, dataFactory.getOWLClassAssertionAxiom(bursaClass, individual));

        assignTypeSubclass(bursa, individual, ontology, manager);

        addDataProperty(manager, ontology, individual, DATA_ID_BURSA, bursa.getIdBursa());
        addDataProperty(manager, ontology, individual, DATA_ID_STUDENT, bursa.getIdStudent());
        if (bursa.getTipBursa() != null) {
            addDataProperty(manager, ontology, individual, DATA_TIP_BURSA, bursa.getTipBursa());
        }

        if (bursa.getIdStudent() != null) {
            OWLNamedIndividual studentInd = studentMapper.getStudentIndividual(bursa.getIdStudent());
            if (studentInd != null) {
                OWLObjectProperty areBursa = dataFactory.getOWLObjectProperty(PROP_ARE_BURSA);
                manager.addAxiom(ontology, dataFactory.getOWLObjectPropertyAssertionAxiom(
                        areBursa, studentInd, individual));
            }
        }

        log.debug("Bursa mapată: id={}, student={}, tip={}",
                bursa.getIdBursa(), bursa.getIdStudent(), bursa.getTipBursa());

        return individual;
    }

    private void assignTypeSubclass(Bursa bursa, OWLNamedIndividual individual,
                                    OWLOntology ontology, OWLOntologyManager manager) {
        String tip = bursa.getTipBursa();
        if (tip == null) return;

        IRI tipClassIRI = switch (tip.toLowerCase()) {
            case "sociala" -> CLASS_BURSA_SOCIALA;
            case "performanta" -> CLASS_BURSA_PERFORMANTA;
            case "merit" -> CLASS_BURSA_MERIT;
            default -> null;
        };

        if (tipClassIRI != null) {
            OWLClass tipClass = dataFactory.getOWLClass(tipClassIRI);
            manager.addAxiom(ontology, dataFactory.getOWLClassAssertionAxiom(tipClass, individual));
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
