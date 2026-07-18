package com.example.demo.service;

import com.example.demo.model.*;
import com.example.demo.ontology.mapper.CameraMapper;
import com.example.demo.ontology.mapper.ImprumutMapper;
import com.example.demo.ontology.mapper.StudentMapper;
import com.example.demo.ontology.schema.UniversityOntologyBuilder;
import com.example.demo.repository.BursaRepository;
import com.example.demo.repository.CazareRepository;
import com.example.demo.repository.StudentAuditRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.model.OWLOntologyManager;
import org.springframework.stereotype.Service;

import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class InconsistencyTestService {

    private final StudentService studentService;
    private final ImprumutBibliotecaService imprumutService;
    private final CameraService cameraService;
    private final CazareRepository cazareRepository;
    private final StudentAuditRepository studentAuditRepository;
    private final BursaRepository bursaRepository;

    private final UniversityOntologyBuilder ontologyBuilder;
    private final StudentMapper studentMapper;
    private final ImprumutMapper imprumutMapper;
    private final CameraMapper cameraMapper;
    private final OWLOntologyManager ontologyManager;

    public Map<String, Object> runAllTests() {
        Map<String, Object> results = new LinkedHashMap<>();
        results.put("timestamp", new Date().toString());

        OWLOntology ontology;
        try {
            ontology = ontologyBuilder.buildOntology();
            results.put("ontology_created", true);
        } catch (OWLOntologyCreationException e) {
            results.put("ontology_created", false);
            results.put("error", e.getMessage());
            return results;
        }

        studentMapper.clearCache();
        imprumutMapper.clearCache();
        cameraMapper.clearCache();

        List<Student> students = studentService.findAll();
        for (Student student : students) {
            studentMapper.mapToIndividual(student, ontology, ontologyManager);
        }
        results.put("students_mapped", students.size());

        results.put("CAZ_5", testCaz5CameraSupraocupata(ontology));
        results.put("CAZ_6", testCaz6An2FaraIstoricAn1());
        results.put("CAZ_7", testCaz7ReturnarefaraImprumut(ontology));
        results.put("CAZ_8", testCaz8BursaSocialaFaraDiscount());
        results.put("CAZ_9", testCaz9ImprumutNonStudent(ontology));

        ontologyManager.removeOntology(ontology);

        return results;
    }

    private Map<String, Object> testCaz5CameraSupraocupata(OWLOntology ontology) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("description", "Camera supraocupata - ocupanti mai multi decat capacitate");

        List<Camera> camere = cameraService.findAll();
        List<Map<String, Object>> inconsistencies = new ArrayList<>();

        for (Camera camera : camere) {
            cameraMapper.mapToIndividual(camera, ontology, ontologyManager);

            List<Cazare> cazari = cazareRepository.findByIdCamera(camera.getIdCamera());
            int ocupanti = cazari.size();

            if (camera.getCapacitate() != null && ocupanti > camera.getCapacitate()) {
                Map<String, Object> inconsistency = new LinkedHashMap<>();
                inconsistency.put("id_camera", camera.getIdCamera());
                inconsistency.put("numar_camera", camera.getNumarCamera());
                inconsistency.put("capacitate", camera.getCapacitate());
                inconsistency.put("ocupanti_actuali", ocupanti);
                inconsistency.put("studenti_afectati", cazari.stream()
                        .map(Cazare::getIdStudent)
                        .toList());
                inconsistencies.add(inconsistency);
            }
        }

        result.put("detected", !inconsistencies.isEmpty());
        result.put("count", inconsistencies.size());
        result.put("details", inconsistencies);

        result.put("mapper_detected", cameraMapper.detectMapperLevelInconsistencies());

        return result;
    }

    private Map<String, Object> testCaz7ReturnarefaraImprumut(OWLOntology ontology) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("description", "Returnare fara imprumut sursa - data_retur != null dar data_imprumut == null");

        List<ImprumutBiblioteca> imprumuturi = imprumutService.findAll();
        List<Map<String, Object>> inconsistencies = new ArrayList<>();

        for (ImprumutBiblioteca imprumut : imprumuturi) {
            imprumutMapper.mapToIndividual(imprumut, ontology, ontologyManager);

            if (imprumut.getDataRetur() != null && imprumut.getDataImprumut() == null) {
                Map<String, Object> inconsistency = new LinkedHashMap<>();
                inconsistency.put("id_imprumut", imprumut.getIdImprumut());
                inconsistency.put("id_student", imprumut.getIdStudent());
                inconsistency.put("titlu_carte", imprumut.getTitluCarte());
                inconsistency.put("data_imprumut", imprumut.getDataImprumut());
                inconsistency.put("data_retur", imprumut.getDataRetur() != null ?
                        imprumut.getDataRetur().toString() : null);
                inconsistencies.add(inconsistency);
            }
        }

        result.put("detected", !inconsistencies.isEmpty());
        result.put("count", inconsistencies.size());
        result.put("details", inconsistencies);

        return result;
    }

    private Map<String, Object> testCaz9ImprumutNonStudent(OWLOntology ontology) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("description", "Imprumut de la non-student - id_student nu exista in colectia studenti");

        Set<Integer> existingStudentIds = new HashSet<>();
        for (Student student : studentService.findAll()) {
            if (student.getIdStudent() != null) {
                existingStudentIds.add(student.getIdStudent());
            }
        }

        List<ImprumutBiblioteca> imprumuturi = imprumutService.findAll();
        List<Map<String, Object>> inconsistencies = new ArrayList<>();

        for (ImprumutBiblioteca imprumut : imprumuturi) {
            if (imprumut.getIdStudent() != null && !existingStudentIds.contains(imprumut.getIdStudent())) {
                Map<String, Object> inconsistency = new LinkedHashMap<>();
                inconsistency.put("id_imprumut", imprumut.getIdImprumut());
                inconsistency.put("id_student_inexistent", imprumut.getIdStudent());
                inconsistency.put("titlu_carte", imprumut.getTitluCarte());
                inconsistencies.add(inconsistency);
            }
        }

        result.put("detected", !inconsistencies.isEmpty());
        result.put("count", inconsistencies.size());
        result.put("details", inconsistencies);

        List<String> mapperInconsistencies = imprumutMapper.detectMapperLevelInconsistencies();
        List<String> caz9FromMapper = mapperInconsistencies.stream()
                .filter(s -> s.contains("CAZ 9"))
                .toList();
        result.put("mapper_detected", caz9FromMapper);

        return result;
    }

    private Map<String, Object> testCaz6An2FaraIstoricAn1() {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("description", "An 2+ fara istoric an 1 - student in anul 2 sau mai mare fara inregistrare pentru anul 1");

        List<Student> students = studentService.findAll();
        List<Map<String, Object>> inconsistencies = new ArrayList<>();

        for (Student student : students) {
            if (student.getAnStudiu() != null && student.getAnStudiu() >= 2) {
                List<StudentAudit> istoricAn1 = studentAuditRepository
                        .findByIdStudentAndAnStudiu(student.getIdStudent(), 1);

                if (istoricAn1.isEmpty()) {
                    Map<String, Object> inconsistency = new LinkedHashMap<>();
                    inconsistency.put("id_student", student.getIdStudent());
                    inconsistency.put("nume", student.getNume());
                    inconsistency.put("an_studiu_curent", student.getAnStudiu());
                    inconsistency.put("istoric_an1_gasit", false);
                    inconsistencies.add(inconsistency);
                }
            }
        }

        result.put("detected", !inconsistencies.isEmpty());
        result.put("count", inconsistencies.size());
        result.put("details", inconsistencies);

        return result;
    }

    private Map<String, Object> testCaz8BursaSocialaFaraDiscount() {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("description", "Bursa sociala fara discount camin - student cu bursa sociala dar fara reducere la cazare");

        List<Bursa> burseSociale = bursaRepository.findByTipBursa("Sociala");
        List<Map<String, Object>> inconsistencies = new ArrayList<>();

        for (Bursa bursa : burseSociale) {
            List<Cazare> cazari = cazareRepository.findByIdStudent(bursa.getIdStudent());

            for (Cazare cazare : cazari) {
                if (cazare.getDiscount() == null || cazare.getDiscount() == 0) {
                    String numeStudent = studentService.findByIdStudent(bursa.getIdStudent())
                            .map(Student::getNume)
                            .orElse("Necunoscut");

                    Map<String, Object> inconsistency = new LinkedHashMap<>();
                    inconsistency.put("id_student", bursa.getIdStudent());
                    inconsistency.put("nume", numeStudent);
                    inconsistency.put("id_bursa", bursa.getIdBursa());
                    inconsistency.put("tip_bursa", bursa.getTipBursa());
                    inconsistency.put("id_cazare", cazare.getIdCazare());
                    inconsistency.put("discount_cazare", cazare.getDiscount() != null ? cazare.getDiscount() : 0);
                    inconsistencies.add(inconsistency);
                }
            }
        }

        result.put("detected", !inconsistencies.isEmpty());
        result.put("count", inconsistencies.size());
        result.put("details", inconsistencies);

        return result;
    }
}
