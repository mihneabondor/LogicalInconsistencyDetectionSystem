package com.example.demo.ontology.mapper;

import com.example.demo.model.ImprumutBiblioteca;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.owlapi.model.*;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.example.demo.ontology.core.OntologyConstants.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class ImprumutMapper implements OWLIndividualMapper<ImprumutBiblioteca> {

    private final OWLDataFactory dataFactory;
    private final StudentMapper studentMapper;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    private final Map<Integer, OWLNamedIndividual> imprumutCache = new HashMap<>();

    private final List<String> detectedInconsistencies = new ArrayList<>();

    @Override
    public OWLNamedIndividual mapToIndividual(ImprumutBiblioteca imprumut, OWLOntology ontology, OWLOntologyManager manager) {
        if (imprumut == null || imprumut.getIdImprumut() == null) {
            return null;
        }

        IRI individualIRI = createIndividualIRI("Imprumut", imprumut.getIdImprumut());
        OWLNamedIndividual individual = dataFactory.getOWLNamedIndividual(individualIRI);

        OWLDeclarationAxiom declaration = dataFactory.getOWLDeclarationAxiom(individual);
        manager.addAxiom(ontology, declaration);

        OWLClass imprumutClass = dataFactory.getOWLClass(CLASS_IMPRUMUT);
        OWLClassAssertionAxiom classAssertion = dataFactory.getOWLClassAssertionAxiom(imprumutClass, individual);
        manager.addAxiom(ontology, classAssertion);

        addDataProperties(imprumut, individual, ontology, manager);

        createStudentRelationship(imprumut, individual, ontology, manager);

        detectInconsistencies(imprumut);

        imprumutCache.put(imprumut.getIdImprumut(), individual);

        log.debug("Imprumut mapat: id={}, student={}, carte={}",
                imprumut.getIdImprumut(), imprumut.getIdStudent(), imprumut.getTitluCarte());

        return individual;
    }

    private void addDataProperties(ImprumutBiblioteca imprumut, OWLNamedIndividual individual,
                                   OWLOntology ontology, OWLOntologyManager manager) {
        if (imprumut.getIdImprumut() != null) {
            addDataPropertyAssertion(ontology, manager, individual, DATA_ID_IMPRUMUT, imprumut.getIdImprumut());
        }

        if (imprumut.getIdStudent() != null) {
            addDataPropertyAssertion(ontology, manager, individual, DATA_ID_STUDENT, imprumut.getIdStudent());
        }

        if (imprumut.getTitluCarte() != null) {
            addDataPropertyAssertion(ontology, manager, individual, DATA_TITLU_CARTE, imprumut.getTitluCarte());
        }

        if (imprumut.getDataImprumut() != null) {
            addDataPropertyAssertion(ontology, manager, individual, DATA_DATA_IMPRUMUT,
                    imprumut.getDataImprumut().format(DATE_FORMATTER));
        }

        OWLDataProperty areDataImprumut = dataFactory.getOWLDataProperty(DATA_ARE_DATA_IMPRUMUT);
        OWLLiteral hasImprumutLiteral = dataFactory.getOWLLiteral(imprumut.getDataImprumut() != null);
        OWLDataPropertyAssertionAxiom hasImprumutAssertion = dataFactory.getOWLDataPropertyAssertionAxiom(
                areDataImprumut, individual, hasImprumutLiteral);
        manager.addAxiom(ontology, hasImprumutAssertion);

        if (imprumut.getDataRetur() != null) {
            addDataPropertyAssertion(ontology, manager, individual, DATA_DATA_RETUR,
                    imprumut.getDataRetur().format(DATE_FORMATTER));
        }

        OWLDataProperty areDataRetur = dataFactory.getOWLDataProperty(DATA_ARE_DATA_RETUR);
        OWLLiteral hasReturLiteral = dataFactory.getOWLLiteral(imprumut.getDataRetur() != null);
        OWLDataPropertyAssertionAxiom hasReturAssertion = dataFactory.getOWLDataPropertyAssertionAxiom(
                areDataRetur, individual, hasReturLiteral);
        manager.addAxiom(ontology, hasReturAssertion);
    }

    private void createStudentRelationship(ImprumutBiblioteca imprumut, OWLNamedIndividual imprumutIndividual,
                                           OWLOntology ontology, OWLOntologyManager manager) {
        if (imprumut.getIdStudent() == null) {
            return;
        }

        OWLNamedIndividual studentIndividual = studentMapper.getStudentIndividual(imprumut.getIdStudent());

        if (studentIndividual != null) {
            OWLObjectProperty areImprumut = dataFactory.getOWLObjectProperty(PROP_ARE_IMPRUMUT);
            OWLObjectPropertyAssertionAxiom propertyAssertion = dataFactory.getOWLObjectPropertyAssertionAxiom(
                    areImprumut, studentIndividual, imprumutIndividual);
            manager.addAxiom(ontology, propertyAssertion);

            OWLObjectProperty imprumutDeLa = dataFactory.getOWLObjectProperty(PROP_IMPRUMUT_DE_LA);
            OWLObjectPropertyAssertionAxiom inverseAssertion = dataFactory.getOWLObjectPropertyAssertionAxiom(
                    imprumutDeLa, imprumutIndividual, studentIndividual);
            manager.addAxiom(ontology, inverseAssertion);
        }
    }

    private void detectInconsistencies(ImprumutBiblioteca imprumut) {
        if (imprumut.getDataRetur() != null && imprumut.getDataImprumut() == null) {
            String message = String.format(
                    "CAZ 7 - Returnare fără împrumut: id_imprumut=%d, id_student=%d, carte='%s' - " +
                            "are data_retur dar data_imprumut este null",
                    imprumut.getIdImprumut(),
                    imprumut.getIdStudent(),
                    imprumut.getTitluCarte()
            );
            detectedInconsistencies.add(message);
            log.warn(message);
        }

        if (imprumut.getIdStudent() != null && !studentMapper.studentExists(imprumut.getIdStudent())) {
            String message = String.format(
                    "CAZ 9 - Împrumut de la non-student: id_imprumut=%d, id_student=%d (inexistent), carte='%s'",
                    imprumut.getIdImprumut(),
                    imprumut.getIdStudent(),
                    imprumut.getTitluCarte()
            );
            detectedInconsistencies.add(message);
            log.warn(message);
        }
    }

    @Override
    public List<String> detectMapperLevelInconsistencies() {
        return new ArrayList<>(detectedInconsistencies);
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

    public OWLNamedIndividual getImprumutIndividual(Integer idImprumut) {
        return imprumutCache.get(idImprumut);
    }

    public void clearCache() {
        imprumutCache.clear();
        detectedInconsistencies.clear();
    }
}
