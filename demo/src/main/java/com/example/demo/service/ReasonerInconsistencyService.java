package com.example.demo.service;

import com.example.demo.model.*;
import com.example.demo.ontology.mapper.*;
import com.example.demo.ontology.schema.InconsistencyClassDefinitions;
import com.example.demo.ontology.schema.UniversityOntologyBuilder;
import com.example.demo.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.HermiT.ReasonerFactory;
import org.semanticweb.owlapi.model.*;
import org.semanticweb.owlapi.reasoner.OWLReasoner;
import org.semanticweb.owlapi.reasoner.OWLReasonerFactory;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

import static com.example.demo.ontology.core.OntologyConstants.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReasonerInconsistencyService {

    private final StudentRepository studentRepository;
    private final ImprumutBibliotecaRepository imprumutRepository;
    private final ContBibliotecaRepository contBibliotecaRepository;
    private final TaxaCaminRepository taxaCaminRepository;
    private final CazareRepository cazareRepository;
    private final CerereCazareRepository cerereCazareRepository;
    private final BursaRepository bursaRepository;

    private final OWLOntologyManager ontologyManager;
    private final OWLDataFactory dataFactory;
    private final UniversityOntologyBuilder ontologyBuilder;
    private final InconsistencyClassDefinitions inconsistencyDefinitions;

    private final StudentMapper studentMapper;
    private final ImprumutMapper imprumutMapper;
    private final ContBibliotecaMapper contBibliotecaMapper;
    private final TaxaCaminMapper taxaCaminMapper;
    private final CazareMapper cazareMapper;
    private final CerereCazareMapper cerereCazareMapper;
    private final BursaMapper bursaMapper;

    public Map<String, Object> detectWithReasoner() {
        Map<String, Object> results = new LinkedHashMap<>();
        results.put("timestamp", new Date().toString());
        results.put("method", "HermiT Reasoner");

        OWLOntology ontology = null;
        OWLReasoner reasoner = null;

        try {
            log.info("Construire ontologie...");
            ontology = ontologyBuilder.buildOntology();

            log.info("Adăugare axiome de inconsistență...");
            inconsistencyDefinitions.addAllDefinitions(ontology, ontologyManager);

            log.info("Mapare entități din MongoDB...");
            mapAllEntities(ontology);

            log.info("Creare HermiT Reasoner...");
            OWLReasonerFactory reasonerFactory = new ReasonerFactory();
            reasoner = reasonerFactory.createReasoner(ontology);

            boolean isConsistent = reasoner.isConsistent();
            results.put("ontology_consistent", isConsistent);
            log.info("Ontologie consistentă: {}", isConsistent);

            results.put("CAZ_1", detectInconsistency(reasoner,
                    CLASS_INCONSISTENTA_EXMATRICULAT_CU_IMPRUMUT,
                    "Exmatriculat cu imprumut nereturnat"));

            results.put("CAZ_2", detectInconsistency(reasoner,
                    CLASS_INCONSISTENTA_ABSOLVENT_CU_RESTANTA,
                    "Absolvent cu restanta camin"));

            results.put("CAZ_3", detectInconsistency(reasoner,
                    CLASS_INCONSISTENTA_CAZAT_FARA_CERERE,
                    "Cazat fara cerere aprobata"));

            results.put("CAZ_4", detectInconsistency(reasoner,
                    CLASS_INCONSISTENTA_CONT_ACTIV_STUDENT_RETRAS,
                    "Cont biblioteca activ pentru student retras"));

            results.put("CAZ_10", detectInconsistency(reasoner,
                    CLASS_INCONSISTENTA_BURSA_PERFORMANTA_MEDIE_MICA,
                    "Bursa performanta cu medie sub 7"));

            log.info("Detectare completă!");

        } catch (OWLOntologyCreationException e) {
            log.error("Eroare la crearea ontologiei: {}", e.getMessage());
            results.put("error", "Eroare la crearea ontologiei: " + e.getMessage());
        } finally {
            if (reasoner != null) {
                reasoner.dispose();
            }
            if (ontology != null) {
                ontologyManager.removeOntology(ontology);
            }
            studentMapper.clearCache();
            imprumutMapper.clearCache();
            contBibliotecaMapper.resetCounter();
        }

        return results;
    }

    private void mapAllEntities(OWLOntology ontology) {
        List<Student> students = studentRepository.findAll();
        for (Student student : students) {
            studentMapper.mapToIndividual(student, ontology, ontologyManager);
        }
        log.debug("Mapați {} studenți", students.size());

        List<CerereCazare> toateCererile = cerereCazareRepository.findAll();
        Set<Integer> studentiCuCerereAprobata = toateCererile.stream()
                .filter(c -> "aprobata".equalsIgnoreCase(c.getStatusCerere()))
                .map(CerereCazare::getIdStudent)
                .collect(Collectors.toSet());

        for (Student student : students) {
            OWLNamedIndividual studentInd = studentMapper.getStudentIndividual(student.getIdStudent());
            if (studentInd != null) {
                boolean areCerereAprobata = studentiCuCerereAprobata.contains(student.getIdStudent());
                OWLDataProperty prop = dataFactory.getOWLDataProperty(DATA_ARE_CERERE_APROBATA);
                ontologyManager.addAxiom(ontology, dataFactory.getOWLDataPropertyAssertionAxiom(
                        prop, studentInd, dataFactory.getOWLLiteral(areCerereAprobata)));
            }
        }
        log.debug("Setat areCerereAprobata pentru {} studenți", students.size());

        List<ImprumutBiblioteca> imprumuturi = imprumutRepository.findAll();
        for (ImprumutBiblioteca imprumut : imprumuturi) {
            imprumutMapper.mapToIndividual(imprumut, ontology, ontologyManager);
        }
        log.debug("Mapate {} împrumuturi", imprumuturi.size());

        List<ContBiblioteca> conturi = contBibliotecaRepository.findAll();
        for (ContBiblioteca cont : conturi) {
            contBibliotecaMapper.mapToIndividual(cont, ontology, ontologyManager);
        }
        log.debug("Mapate {} conturi bibliotecă", conturi.size());

        List<TaxaCamin> taxe = taxaCaminRepository.findAll();
        for (TaxaCamin taxa : taxe) {
            taxaCaminMapper.mapToIndividual(taxa, ontology, ontologyManager);
        }
        log.debug("Mapate {} taxe cămin", taxe.size());

        List<Cazare> cazari = cazareRepository.findAll();
        for (Cazare cazare : cazari) {
            cazareMapper.mapToIndividual(cazare, ontology, ontologyManager);
        }
        log.debug("Mapate {} cazări", cazari.size());

        List<CerereCazare> cereri = cerereCazareRepository.findAll();
        for (CerereCazare cerere : cereri) {
            cerereCazareMapper.mapToIndividual(cerere, ontology, ontologyManager);
        }
        log.debug("Mapate {} cereri cazare", cereri.size());

        List<Bursa> burse = bursaRepository.findAll();
        for (Bursa bursa : burse) {
            bursaMapper.mapToIndividual(bursa, ontology, ontologyManager);
        }
        log.debug("Mapate {} burse", burse.size());
    }

    private Map<String, Object> detectInconsistency(OWLReasoner reasoner, IRI classIRI, String description) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("description", description);

        try {
            OWLClass inconsistencyClass = dataFactory.getOWLClass(classIRI);

            Set<OWLNamedIndividual> instances = reasoner.getInstances(inconsistencyClass, false)
                    .getFlattened();

            result.put("detected", !instances.isEmpty());
            result.put("count", instances.size());

            List<String> individuals = instances.stream()
                    .map(ind -> ind.getIRI().getShortForm())
                    .collect(Collectors.toList());
            result.put("individuals", individuals);

            List<Integer> studentIds = individuals.stream()
                    .filter(name -> name.startsWith("Student_"))
                    .map(name -> {
                        try {
                            return Integer.parseInt(name.replace("Student_", ""));
                        } catch (NumberFormatException e) {
                            return null;
                        }
                    })
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());

            if (!studentIds.isEmpty()) {
                result.put("student_ids", studentIds);
            }

            log.info("{}: {} instanțe detectate - {}",
                    classIRI.getShortForm(), instances.size(), individuals);

        } catch (Exception e) {
            log.error("Eroare la detectarea {}: {}", classIRI.getShortForm(), e.getMessage());
            result.put("error", e.getMessage());
            result.put("detected", false);
            result.put("count", 0);
        }

        return result;
    }
}
