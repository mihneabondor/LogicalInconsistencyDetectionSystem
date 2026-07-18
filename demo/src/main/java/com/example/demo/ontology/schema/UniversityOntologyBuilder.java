package com.example.demo.ontology.schema;

import com.example.demo.ontology.core.OntologyConstants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.owlapi.model.*;
import org.springframework.stereotype.Component;

import static com.example.demo.ontology.core.OntologyConstants.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class UniversityOntologyBuilder {

    private final OWLOntologyManager ontologyManager;
    private final OWLDataFactory dataFactory;

    public OWLOntology buildOntology() throws OWLOntologyCreationException {
        OWLOntology ontology = ontologyManager.createOntology(ONTOLOGY_IRI);

        declareMainClasses(ontology);
        declareStudentStatusSubclasses(ontology);
        declareContStatusSubclasses(ontology);
        declareBursaTypeSubclasses(ontology);
        declareCerereStatusSubclasses(ontology);
        declareInconsistencyClasses(ontology);
        declareObjectProperties(ontology);
        declareDataProperties(ontology);

        log.info("Ontologia universitară creată cu succes. IRI: {}", ONTOLOGY_IRI);
        return ontology;
    }

    private void declareMainClasses(OWLOntology ontology) {
        declareClass(ontology, CLASS_STUDENT);
        declareClass(ontology, CLASS_IMPRUMUT);
        declareClass(ontology, CLASS_CONT_BIBLIOTECA);
        declareClass(ontology, CLASS_CAMERA);
        declareClass(ontology, CLASS_CAZARE);
        declareClass(ontology, CLASS_CERERE_CAZARE);
        declareClass(ontology, CLASS_TAXA_CAMIN);
        declareClass(ontology, CLASS_BURSA);
        declareClass(ontology, CLASS_STUDENT_AUDIT);

        log.debug("Clase principale declarate: Student, Imprumut, ContBiblioteca, Camera, Cazare, CerereCazare, TaxaCamin, Bursa, StudentAudit");
    }

    private void declareStudentStatusSubclasses(OWLOntology ontology) {
        OWLClass studentClass = dataFactory.getOWLClass(CLASS_STUDENT);

        declareSubclass(ontology, CLASS_STUDENT_ACTIV, studentClass);
        declareSubclass(ontology, CLASS_STUDENT_EXMATRICULAT, studentClass);
        declareSubclass(ontology, CLASS_STUDENT_ABSOLVENT, studentClass);
        declareSubclass(ontology, CLASS_STUDENT_RETRAS, studentClass);
        declareSubclass(ontology, CLASS_STUDENT_SUSPENDAT, studentClass);

        OWLClass[] statusClasses = {
                dataFactory.getOWLClass(CLASS_STUDENT_ACTIV),
                dataFactory.getOWLClass(CLASS_STUDENT_EXMATRICULAT),
                dataFactory.getOWLClass(CLASS_STUDENT_ABSOLVENT),
                dataFactory.getOWLClass(CLASS_STUDENT_RETRAS),
                dataFactory.getOWLClass(CLASS_STUDENT_SUSPENDAT)
        };
        OWLDisjointClassesAxiom disjointAxiom = dataFactory.getOWLDisjointClassesAxiom(statusClasses);
        ontologyManager.addAxiom(ontology, disjointAxiom);

        log.debug("Subclase status student declarate și disjuncte: Activ, Exmatriculat, Absolvent, Retras, Suspendat");
    }

    private void declareContStatusSubclasses(OWLOntology ontology) {
        OWLClass contClass = dataFactory.getOWLClass(CLASS_CONT_BIBLIOTECA);

        declareSubclass(ontology, CLASS_CONT_ACTIV, contClass);
        declareSubclass(ontology, CLASS_CONT_INACTIV, contClass);
        declareSubclass(ontology, CLASS_CONT_SUSPENDAT, contClass);

        OWLClass[] statusClasses = {
                dataFactory.getOWLClass(CLASS_CONT_ACTIV),
                dataFactory.getOWLClass(CLASS_CONT_INACTIV),
                dataFactory.getOWLClass(CLASS_CONT_SUSPENDAT)
        };
        OWLDisjointClassesAxiom disjointAxiom = dataFactory.getOWLDisjointClassesAxiom(statusClasses);
        ontologyManager.addAxiom(ontology, disjointAxiom);

        log.debug("Subclase status cont declarate și disjuncte: Activ, Inactiv, Suspendat");
    }

    private void declareBursaTypeSubclasses(OWLOntology ontology) {
        OWLClass bursaClass = dataFactory.getOWLClass(CLASS_BURSA);

        declareSubclass(ontology, CLASS_BURSA_SOCIALA, bursaClass);
        declareSubclass(ontology, CLASS_BURSA_PERFORMANTA, bursaClass);
        declareSubclass(ontology, CLASS_BURSA_MERIT, bursaClass);

        OWLClass[] typeClasses = {
                dataFactory.getOWLClass(CLASS_BURSA_SOCIALA),
                dataFactory.getOWLClass(CLASS_BURSA_PERFORMANTA),
                dataFactory.getOWLClass(CLASS_BURSA_MERIT)
        };
        OWLDisjointClassesAxiom disjointAxiom = dataFactory.getOWLDisjointClassesAxiom(typeClasses);
        ontologyManager.addAxiom(ontology, disjointAxiom);

        log.debug("Subclase tip bursă declarate și disjuncte: Sociala, Performanta, Merit");
    }

    private void declareCerereStatusSubclasses(OWLOntology ontology) {
        OWLClass cerereClass = dataFactory.getOWLClass(CLASS_CERERE_CAZARE);

        declareSubclass(ontology, CLASS_CERERE_APROBATA, cerereClass);
        declareSubclass(ontology, CLASS_CERERE_RESPINSA, cerereClass);
        declareSubclass(ontology, CLASS_CERERE_IN_ASTEPTARE, cerereClass);

        OWLClass[] statusClasses = {
                dataFactory.getOWLClass(CLASS_CERERE_APROBATA),
                dataFactory.getOWLClass(CLASS_CERERE_RESPINSA),
                dataFactory.getOWLClass(CLASS_CERERE_IN_ASTEPTARE)
        };
        OWLDisjointClassesAxiom disjointAxiom = dataFactory.getOWLDisjointClassesAxiom(statusClasses);
        ontologyManager.addAxiom(ontology, disjointAxiom);

        log.debug("Subclase status cerere declarate și disjuncte: Aprobata, Respinsa, InAsteptare");
    }

    private void declareInconsistencyClasses(OWLOntology ontology) {
        declareClass(ontology, CLASS_INCONSISTENTA_EXMATRICULAT_CU_IMPRUMUT);
        declareClass(ontology, CLASS_INCONSISTENTA_ABSOLVENT_CU_RESTANTA);
        declareClass(ontology, CLASS_INCONSISTENTA_CAZAT_FARA_CERERE);
        declareClass(ontology, CLASS_INCONSISTENTA_CONT_ACTIV_STUDENT_RETRAS);
        declareClass(ontology, CLASS_INCONSISTENTA_CAMERA_SUPRAOCUPATA);
        declareClass(ontology, CLASS_INCONSISTENTA_AN2_FARA_ISTORIC_AN1);
        declareClass(ontology, CLASS_INCONSISTENTA_RETURNARE_FARA_IMPRUMUT);
        declareClass(ontology, CLASS_INCONSISTENTA_BURSA_SOCIALA_FARA_DISCOUNT);
        declareClass(ontology, CLASS_INCONSISTENTA_IMPRUMUT_NON_STUDENT);
        declareClass(ontology, CLASS_INCONSISTENTA_BURSA_PERFORMANTA_MEDIE_MICA);

        log.debug("Clase de inconsistență declarate: 10 tipuri");
    }

    private void declareObjectProperties(OWLOntology ontology) {
        declareObjectProperty(ontology, PROP_ARE_IMPRUMUT, CLASS_STUDENT, CLASS_IMPRUMUT);
        declareObjectProperty(ontology, PROP_ARE_CONT_BIBLIOTECA, CLASS_STUDENT, CLASS_CONT_BIBLIOTECA);
        declareObjectProperty(ontology, PROP_ARE_CAZARE, CLASS_STUDENT, CLASS_CAZARE);
        declareObjectProperty(ontology, PROP_ARE_CERERE_CAZARE, CLASS_STUDENT, CLASS_CERERE_CAZARE);
        declareObjectProperty(ontology, PROP_ARE_TAXA_CAMIN, CLASS_STUDENT, CLASS_TAXA_CAMIN);
        declareObjectProperty(ontology, PROP_ARE_BURSA, CLASS_STUDENT, CLASS_BURSA);
        declareObjectProperty(ontology, PROP_ARE_ISTORIC_ACADEMIC, CLASS_STUDENT, CLASS_STUDENT_AUDIT);

        declareObjectProperty(ontology, PROP_IN_CAMERA, CLASS_CAZARE, CLASS_CAMERA);

        declareObjectProperty(ontology, PROP_APARTINE_STUDENTULUI, null, CLASS_STUDENT);

        declareInverseProperty(ontology, PROP_IMPRUMUT_DE_LA, PROP_ARE_IMPRUMUT);
        declareInverseProperty(ontology, PROP_CONT_AL, PROP_ARE_CONT_BIBLIOTECA);
        declareInverseProperty(ontology, PROP_CAZARE_A, PROP_ARE_CAZARE);
        declareInverseProperty(ontology, PROP_CERERE_DE_LA, PROP_ARE_CERERE_CAZARE);

        log.debug("Proprietăți obiect declarate cu domain/range");
    }

    private void declareDataProperties(OWLOntology ontology) {
        declareDataProperty(ontology, DATA_ID_STUDENT, CLASS_STUDENT);
        declareDataProperty(ontology, DATA_NUME, CLASS_STUDENT);
        declareDataProperty(ontology, DATA_AN_STUDIU, CLASS_STUDENT);
        declareDataProperty(ontology, DATA_STATUS_ACADEMIC, CLASS_STUDENT);
        declareDataProperty(ontology, DATA_MEDIE, CLASS_STUDENT);

        declareDataProperty(ontology, DATA_ID_IMPRUMUT, CLASS_IMPRUMUT);
        declareDataProperty(ontology, DATA_TITLU_CARTE, CLASS_IMPRUMUT);
        declareDataProperty(ontology, DATA_DATA_IMPRUMUT, CLASS_IMPRUMUT);
        declareDataProperty(ontology, DATA_DATA_RETUR, CLASS_IMPRUMUT);
        declareDataProperty(ontology, DATA_ARE_DATA_IMPRUMUT, CLASS_IMPRUMUT);
        declareDataProperty(ontology, DATA_ARE_DATA_RETUR, CLASS_IMPRUMUT);

        declareDataProperty(ontology, DATA_ID_CONT, CLASS_CONT_BIBLIOTECA);
        declareDataProperty(ontology, DATA_STATUS_CONT, CLASS_CONT_BIBLIOTECA);

        declareDataProperty(ontology, DATA_ID_CAMERA, CLASS_CAMERA);
        declareDataProperty(ontology, DATA_CLADIRE, CLASS_CAMERA);
        declareDataProperty(ontology, DATA_ETAJ, CLASS_CAMERA);
        declareDataProperty(ontology, DATA_NUMAR_CAMERA, CLASS_CAMERA);
        declareDataProperty(ontology, DATA_CAPACITATE, CLASS_CAMERA);
        declareDataProperty(ontology, DATA_OCUPANTI_ACTUALI, CLASS_CAMERA);
        declareDataProperty(ontology, DATA_ESTE_SUPRAOCUPATA, CLASS_CAMERA);

        declareDataProperty(ontology, DATA_ID_CAZARE, CLASS_CAZARE);
        declareDataProperty(ontology, DATA_DATA_INCEPUT, CLASS_CAZARE);
        declareDataProperty(ontology, DATA_DATA_SFARSIT, CLASS_CAZARE);
        declareDataProperty(ontology, DATA_DISCOUNT, CLASS_CAZARE);

        declareDataProperty(ontology, DATA_ID_CERERE, CLASS_CERERE_CAZARE);
        declareDataProperty(ontology, DATA_STATUS_CERERE, CLASS_CERERE_CAZARE);
        declareDataProperty(ontology, DATA_DATA_CERERE, CLASS_CERERE_CAZARE);

        declareDataProperty(ontology, DATA_ID_TAXA, CLASS_TAXA_CAMIN);
        declareDataProperty(ontology, DATA_SUMA_TOTALA, CLASS_TAXA_CAMIN);
        declareDataProperty(ontology, DATA_SUMA_PLATITA, CLASS_TAXA_CAMIN);
        declareDataProperty(ontology, DATA_SUMA_RESTANTA, CLASS_TAXA_CAMIN);
        declareDataProperty(ontology, DATA_ARE_RESTANTA, CLASS_TAXA_CAMIN);

        declareDataProperty(ontology, DATA_ID_BURSA, CLASS_BURSA);
        declareDataProperty(ontology, DATA_TIP_BURSA, CLASS_BURSA);
        declareDataProperty(ontology, DATA_SUMA_BURSA, CLASS_BURSA);

        declareDataProperty(ontology, DATA_ID_AUDIT, CLASS_STUDENT_AUDIT);
        declareDataProperty(ontology, DATA_AN_ACADEMIC, CLASS_STUDENT_AUDIT);

        log.debug("Proprietăți de date declarate");
    }

    private void declareClass(OWLOntology ontology, IRI classIRI) {
        OWLClass owlClass = dataFactory.getOWLClass(classIRI);
        OWLDeclarationAxiom declarationAxiom = dataFactory.getOWLDeclarationAxiom(owlClass);
        ontologyManager.addAxiom(ontology, declarationAxiom);
    }

    private void declareSubclass(OWLOntology ontology, IRI subclassIRI, OWLClass superclass) {
        OWLClass subclass = dataFactory.getOWLClass(subclassIRI);
        OWLDeclarationAxiom declarationAxiom = dataFactory.getOWLDeclarationAxiom(subclass);
        OWLSubClassOfAxiom subclassAxiom = dataFactory.getOWLSubClassOfAxiom(subclass, superclass);
        ontologyManager.addAxiom(ontology, declarationAxiom);
        ontologyManager.addAxiom(ontology, subclassAxiom);
    }

    private void declareObjectProperty(OWLOntology ontology, IRI propertyIRI, IRI domainIRI, IRI rangeIRI) {
        OWLObjectProperty property = dataFactory.getOWLObjectProperty(propertyIRI);
        OWLDeclarationAxiom declarationAxiom = dataFactory.getOWLDeclarationAxiom(property);
        ontologyManager.addAxiom(ontology, declarationAxiom);

        if (domainIRI != null) {
            OWLClass domain = dataFactory.getOWLClass(domainIRI);
            OWLObjectPropertyDomainAxiom domainAxiom = dataFactory.getOWLObjectPropertyDomainAxiom(property, domain);
            ontologyManager.addAxiom(ontology, domainAxiom);
        }

        if (rangeIRI != null) {
            OWLClass range = dataFactory.getOWLClass(rangeIRI);
            OWLObjectPropertyRangeAxiom rangeAxiom = dataFactory.getOWLObjectPropertyRangeAxiom(property, range);
            ontologyManager.addAxiom(ontology, rangeAxiom);
        }
    }

    private void declareInverseProperty(OWLOntology ontology, IRI inverseIRI, IRI originalIRI) {
        OWLObjectProperty inverseProperty = dataFactory.getOWLObjectProperty(inverseIRI);
        OWLObjectProperty originalProperty = dataFactory.getOWLObjectProperty(originalIRI);

        OWLDeclarationAxiom declarationAxiom = dataFactory.getOWLDeclarationAxiom(inverseProperty);
        OWLInverseObjectPropertiesAxiom inverseAxiom = dataFactory.getOWLInverseObjectPropertiesAxiom(inverseProperty, originalProperty);

        ontologyManager.addAxiom(ontology, declarationAxiom);
        ontologyManager.addAxiom(ontology, inverseAxiom);
    }

    private void declareDataProperty(OWLOntology ontology, IRI propertyIRI, IRI domainIRI) {
        OWLDataProperty property = dataFactory.getOWLDataProperty(propertyIRI);
        OWLDeclarationAxiom declarationAxiom = dataFactory.getOWLDeclarationAxiom(property);
        ontologyManager.addAxiom(ontology, declarationAxiom);

        if (domainIRI != null) {
            OWLClass domain = dataFactory.getOWLClass(domainIRI);
            OWLDataPropertyDomainAxiom domainAxiom = dataFactory.getOWLDataPropertyDomainAxiom(property, domain);
            ontologyManager.addAxiom(ontology, domainAxiom);
        }
    }
}
