package com.example.demo.ontology.mapper;

import com.example.demo.model.Student;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.owlapi.model.*;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

import static com.example.demo.ontology.core.OntologyConstants.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class StudentMapper implements OWLIndividualMapper<Student> {

    private final OWLDataFactory dataFactory;

    private final Map<Integer, OWLNamedIndividual> studentCache = new HashMap<>();

    @Override
    public OWLNamedIndividual mapToIndividual(Student student, OWLOntology ontology, OWLOntologyManager manager) {
        if (student == null || student.getIdStudent() == null) {
            return null;
        }

        IRI individualIRI = createIndividualIRI("Student", student.getIdStudent());
        OWLNamedIndividual individual = dataFactory.getOWLNamedIndividual(individualIRI);

        OWLDeclarationAxiom declaration = dataFactory.getOWLDeclarationAxiom(individual);
        manager.addAxiom(ontology, declaration);

        OWLClass studentClass = dataFactory.getOWLClass(CLASS_STUDENT);
        OWLClassAssertionAxiom classAssertion = dataFactory.getOWLClassAssertionAxiom(studentClass, individual);
        manager.addAxiom(ontology, classAssertion);

        assignStatusSubclass(student, individual, ontology, manager);

        addDataProperties(student, individual, ontology, manager);

        studentCache.put(student.getIdStudent(), individual);

        log.debug("Student mapat: {} (id={}, status={})",
                student.getNume(), student.getIdStudent(), student.getStatusAcademic());

        return individual;
    }

    private void assignStatusSubclass(Student student, OWLNamedIndividual individual,
                                      OWLOntology ontology, OWLOntologyManager manager) {
        String status = student.getStatusAcademic();
        if (status == null) {
            return;
        }

        IRI statusClassIRI = getStatusClassIRI(status);
        if (statusClassIRI != null) {
            OWLClass statusClass = dataFactory.getOWLClass(statusClassIRI);
            OWLClassAssertionAxiom statusAssertion = dataFactory.getOWLClassAssertionAxiom(statusClass, individual);
            manager.addAxiom(ontology, statusAssertion);
        }
    }

    private IRI getStatusClassIRI(String status) {
        return switch (status.toLowerCase()) {
            case "activ" -> CLASS_STUDENT_ACTIV;
            case "exmatriculat" -> CLASS_STUDENT_EXMATRICULAT;
            case "absolvent" -> CLASS_STUDENT_ABSOLVENT;
            case "retras" -> CLASS_STUDENT_RETRAS;
            case "suspendat" -> CLASS_STUDENT_SUSPENDAT;
            default -> {
                log.warn("Status academic necunoscut: {}", status);
                yield null;
            }
        };
    }

    private void addDataProperties(Student student, OWLNamedIndividual individual,
                                   OWLOntology ontology, OWLOntologyManager manager) {
        if (student.getIdStudent() != null) {
            addDataPropertyAssertion(ontology, manager, individual, DATA_ID_STUDENT, student.getIdStudent());
        }

        if (student.getNume() != null) {
            addDataPropertyAssertion(ontology, manager, individual, DATA_NUME, student.getNume());
        }

        if (student.getAnStudiu() != null) {
            addDataPropertyAssertion(ontology, manager, individual, DATA_AN_STUDIU, student.getAnStudiu());
        }

        if (student.getStatusAcademic() != null) {
            addDataPropertyAssertion(ontology, manager, individual, DATA_STATUS_ACADEMIC, student.getStatusAcademic());
        }

        if (student.getMedie() != null) {
            addDataPropertyAssertion(ontology, manager, individual, DATA_MEDIE, student.getMedie());

            IRI medieMicaIRI = IRI.create(BASE_IRI + "areMedieSub7");
            OWLDataProperty areMedieSub7 = dataFactory.getOWLDataProperty(medieMicaIRI);
            boolean medieSub7 = student.getMedie() < 7.0;
            OWLLiteral literalValue = dataFactory.getOWLLiteral(medieSub7);
            OWLDataPropertyAssertionAxiom assertion = dataFactory.getOWLDataPropertyAssertionAxiom(
                    areMedieSub7, individual, literalValue);
            manager.addAxiom(ontology, assertion);
        }
    }

    private void addDataPropertyAssertion(OWLOntology ontology, OWLOntologyManager manager,
                                          OWLNamedIndividual individual, IRI propertyIRI, Object value) {
        OWLDataProperty property = dataFactory.getOWLDataProperty(propertyIRI);
        OWLLiteral literal;

        if (value instanceof Integer intVal) {
            literal = dataFactory.getOWLLiteral(intVal);
        } else if (value instanceof Double doubleVal) {
            literal = dataFactory.getOWLLiteral(doubleVal);
        } else if (value instanceof Boolean boolVal) {
            literal = dataFactory.getOWLLiteral(boolVal);
        } else {
            literal = dataFactory.getOWLLiteral(value.toString());
        }

        OWLDataPropertyAssertionAxiom assertion = dataFactory.getOWLDataPropertyAssertionAxiom(property, individual, literal);
        manager.addAxiom(ontology, assertion);
    }

    public OWLNamedIndividual getStudentIndividual(Integer idStudent) {
        return studentCache.get(idStudent);
    }

    public boolean studentExists(Integer idStudent) {
        return studentCache.containsKey(idStudent);
    }

    public void clearCache() {
        studentCache.clear();
    }
}
