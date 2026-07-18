package com.example.demo.ontology.schema;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.owlapi.model.*;
import org.springframework.stereotype.Component;

import static com.example.demo.ontology.core.OntologyConstants.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class InconsistencyClassDefinitions {

    private final OWLDataFactory dataFactory;

    public void addAllDefinitions(OWLOntology ontology, OWLOntologyManager manager) {
        addExmatriculatCuImprumutDefinition(ontology, manager);
        addAbsolventCuRestantaDefinition(ontology, manager);
        addCazatFaraCerereDefinition(ontology, manager);
        addContActivStudentRetrasDefinition(ontology, manager);
        addBursaPerformantaMedieMicaDefinition(ontology, manager);

        log.info("Definițiile de inconsistență adăugate pentru 5 cazuri (axiome OWL)");
        log.info("Restul cazurilor (5,6,7,8,9) vor fi detectate prin mappere");
    }

    private void addExmatriculatCuImprumutDefinition(OWLOntology ontology, OWLOntologyManager manager) {
        OWLClass inconsistencyClass = dataFactory.getOWLClass(CLASS_INCONSISTENTA_EXMATRICULAT_CU_IMPRUMUT);
        OWLClass studentExmatriculat = dataFactory.getOWLClass(CLASS_STUDENT_EXMATRICULAT);
        OWLObjectProperty areImprumut = dataFactory.getOWLObjectProperty(PROP_ARE_IMPRUMUT);
        OWLClass imprumutClass = dataFactory.getOWLClass(CLASS_IMPRUMUT);
        OWLDataProperty areDataRetur = dataFactory.getOWLDataProperty(DATA_ARE_DATA_RETUR);

        OWLDataHasValue noReturnDate = dataFactory.getOWLDataHasValue(areDataRetur, dataFactory.getOWLLiteral(false));
        OWLObjectIntersectionOf imprumutNereturnat = dataFactory.getOWLObjectIntersectionOf(
                imprumutClass,
                noReturnDate
        );

        OWLObjectSomeValuesFrom hasUnreturnedBook = dataFactory.getOWLObjectSomeValuesFrom(areImprumut, imprumutNereturnat);
        OWLObjectIntersectionOf definition = dataFactory.getOWLObjectIntersectionOf(
                studentExmatriculat,
                hasUnreturnedBook
        );

        OWLEquivalentClassesAxiom axiom = dataFactory.getOWLEquivalentClassesAxiom(inconsistencyClass, definition);
        manager.addAxiom(ontology, axiom);

        log.debug("CAZ 1: Definiție adăugată - Exmatriculat cu împrumut nereturnat");
    }

    private void addAbsolventCuRestantaDefinition(OWLOntology ontology, OWLOntologyManager manager) {
        OWLClass inconsistencyClass = dataFactory.getOWLClass(CLASS_INCONSISTENTA_ABSOLVENT_CU_RESTANTA);
        OWLClass studentAbsolvent = dataFactory.getOWLClass(CLASS_STUDENT_ABSOLVENT);
        OWLObjectProperty areTaxaCamin = dataFactory.getOWLObjectProperty(PROP_ARE_TAXA_CAMIN);
        OWLClass taxaCaminClass = dataFactory.getOWLClass(CLASS_TAXA_CAMIN);
        OWLDataProperty areRestanta = dataFactory.getOWLDataProperty(DATA_ARE_RESTANTA);

        OWLDataHasValue hasRestanta = dataFactory.getOWLDataHasValue(areRestanta, dataFactory.getOWLLiteral(true));
        OWLObjectIntersectionOf taxaCuRestanta = dataFactory.getOWLObjectIntersectionOf(
                taxaCaminClass,
                hasRestanta
        );

        OWLObjectSomeValuesFrom hasTaxaRestanta = dataFactory.getOWLObjectSomeValuesFrom(areTaxaCamin, taxaCuRestanta);
        OWLObjectIntersectionOf definition = dataFactory.getOWLObjectIntersectionOf(
                studentAbsolvent,
                hasTaxaRestanta
        );

        OWLEquivalentClassesAxiom axiom = dataFactory.getOWLEquivalentClassesAxiom(inconsistencyClass, definition);
        manager.addAxiom(ontology, axiom);

        log.debug("CAZ 2: Definiție adăugată - Absolvent cu restanță cămin");
    }

    private void addCazatFaraCerereDefinition(OWLOntology ontology, OWLOntologyManager manager) {
        OWLClass inconsistencyClass = dataFactory.getOWLClass(CLASS_INCONSISTENTA_CAZAT_FARA_CERERE);
        OWLClass studentClass = dataFactory.getOWLClass(CLASS_STUDENT);
        OWLObjectProperty areCazare = dataFactory.getOWLObjectProperty(PROP_ARE_CAZARE);
        OWLClass cazareClass = dataFactory.getOWLClass(CLASS_CAZARE);

        OWLObjectSomeValuesFrom hasCazare = dataFactory.getOWLObjectSomeValuesFrom(areCazare, cazareClass);

        OWLDataProperty areCerereAprobata = dataFactory.getOWLDataProperty(DATA_ARE_CERERE_APROBATA);
        OWLDataHasValue noCerereAprobata = dataFactory.getOWLDataHasValue(areCerereAprobata, dataFactory.getOWLLiteral(false));

        OWLObjectIntersectionOf definition = dataFactory.getOWLObjectIntersectionOf(
                studentClass,
                hasCazare,
                noCerereAprobata
        );

        OWLEquivalentClassesAxiom axiom = dataFactory.getOWLEquivalentClassesAxiom(inconsistencyClass, definition);
        manager.addAxiom(ontology, axiom);

        OWLDeclarationAxiom propDecl = dataFactory.getOWLDeclarationAxiom(areCerereAprobata);
        manager.addAxiom(ontology, propDecl);

        log.debug("CAZ 3: Definiție adăugată - Cazat fără cerere aprobată");
    }

    private void addContActivStudentRetrasDefinition(OWLOntology ontology, OWLOntologyManager manager) {
        OWLClass inconsistencyClass = dataFactory.getOWLClass(CLASS_INCONSISTENTA_CONT_ACTIV_STUDENT_RETRAS);
        OWLClass studentRetras = dataFactory.getOWLClass(CLASS_STUDENT_RETRAS);
        OWLObjectProperty areContBiblioteca = dataFactory.getOWLObjectProperty(PROP_ARE_CONT_BIBLIOTECA);
        OWLClass contActiv = dataFactory.getOWLClass(CLASS_CONT_ACTIV);

        OWLObjectSomeValuesFrom hasContActiv = dataFactory.getOWLObjectSomeValuesFrom(areContBiblioteca, contActiv);
        OWLObjectIntersectionOf definition = dataFactory.getOWLObjectIntersectionOf(
                studentRetras,
                hasContActiv
        );

        OWLEquivalentClassesAxiom axiom = dataFactory.getOWLEquivalentClassesAxiom(inconsistencyClass, definition);
        manager.addAxiom(ontology, axiom);

        log.debug("CAZ 4: Definiție adăugată - Cont activ pentru student retras");
    }

    private void addBursaPerformantaMedieMicaDefinition(OWLOntology ontology, OWLOntologyManager manager) {
        OWLClass inconsistencyClass = dataFactory.getOWLClass(CLASS_INCONSISTENTA_BURSA_PERFORMANTA_MEDIE_MICA);
        OWLClass studentClass = dataFactory.getOWLClass(CLASS_STUDENT);
        OWLObjectProperty areBursa = dataFactory.getOWLObjectProperty(PROP_ARE_BURSA);
        OWLClass bursaPerformanta = dataFactory.getOWLClass(CLASS_BURSA_PERFORMANTA);

        IRI medieMicaIRI = IRI.create(BASE_IRI + "areMedieSub7");
        OWLDataProperty areMedieSub7 = dataFactory.getOWLDataProperty(medieMicaIRI);

        OWLObjectSomeValuesFrom hasBursaPerformanta = dataFactory.getOWLObjectSomeValuesFrom(areBursa, bursaPerformanta);
        OWLDataHasValue hasMedieMica = dataFactory.getOWLDataHasValue(areMedieSub7, dataFactory.getOWLLiteral(true));

        OWLObjectIntersectionOf definition = dataFactory.getOWLObjectIntersectionOf(
                studentClass,
                hasBursaPerformanta,
                hasMedieMica
        );

        OWLEquivalentClassesAxiom axiom = dataFactory.getOWLEquivalentClassesAxiom(inconsistencyClass, definition);
        manager.addAxiom(ontology, axiom);

        OWLDeclarationAxiom propDecl = dataFactory.getOWLDeclarationAxiom(areMedieSub7);
        manager.addAxiom(ontology, propDecl);

        log.debug("CAZ 10: Definiție adăugată - Bursă performanță cu medie mică");
    }
}
