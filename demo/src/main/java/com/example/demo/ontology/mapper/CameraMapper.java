package com.example.demo.ontology.mapper;

import com.example.demo.model.Camera;
import com.example.demo.model.Cazare;
import com.example.demo.repository.CazareRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.owlapi.model.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.example.demo.ontology.core.OntologyConstants.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class CameraMapper implements OWLIndividualMapper<Camera> {

    private final OWLDataFactory dataFactory;
    private final CazareRepository cazareRepository;

    private final Map<Integer, OWLNamedIndividual> cameraCache = new HashMap<>();

    private final List<String> detectedInconsistencies = new ArrayList<>();

    private final Map<Integer, Integer> ocupantiPerCamera = new HashMap<>();

    @Override
    public OWLNamedIndividual mapToIndividual(Camera camera, OWLOntology ontology, OWLOntologyManager manager) {
        if (camera == null || camera.getIdCamera() == null) {
            return null;
        }

        IRI individualIRI = createIndividualIRI("Camera", camera.getIdCamera());
        OWLNamedIndividual individual = dataFactory.getOWLNamedIndividual(individualIRI);

        OWLDeclarationAxiom declaration = dataFactory.getOWLDeclarationAxiom(individual);
        manager.addAxiom(ontology, declaration);

        OWLClass cameraClass = dataFactory.getOWLClass(CLASS_CAMERA);
        OWLClassAssertionAxiom classAssertion = dataFactory.getOWLClassAssertionAxiom(cameraClass, individual);
        manager.addAxiom(ontology, classAssertion);

        int ocupantiActuali = calculateOcupanti(camera.getIdCamera());
        ocupantiPerCamera.put(camera.getIdCamera(), ocupantiActuali);

        addDataProperties(camera, individual, ocupantiActuali, ontology, manager);

        detectSupraocupare(camera, ocupantiActuali, individual, ontology, manager);

        cameraCache.put(camera.getIdCamera(), individual);

        log.debug("Camera mapată: id={}, numar={}, capacitate={}, ocupanți={}",
                camera.getIdCamera(), camera.getNumarCamera(), camera.getCapacitate(), ocupantiActuali);

        return individual;
    }

    private int calculateOcupanti(Integer idCamera) {
        List<Cazare> cazari = cazareRepository.findByIdCamera(idCamera);
        return cazari.size();
    }

    private void addDataProperties(Camera camera, OWLNamedIndividual individual, int ocupantiActuali,
                                   OWLOntology ontology, OWLOntologyManager manager) {
        if (camera.getIdCamera() != null) {
            addDataPropertyAssertion(ontology, manager, individual, DATA_ID_CAMERA, camera.getIdCamera());
        }

        if (camera.getNumarCamera() != null) {
            addDataPropertyAssertion(ontology, manager, individual, DATA_NUMAR_CAMERA, camera.getNumarCamera());
        }

        if (camera.getCapacitate() != null) {
            addDataPropertyAssertion(ontology, manager, individual, DATA_CAPACITATE, camera.getCapacitate());
        }

        addDataPropertyAssertion(ontology, manager, individual, DATA_OCUPANTI_ACTUALI, ocupantiActuali);

        boolean supraocupata = camera.getCapacitate() != null && ocupantiActuali > camera.getCapacitate();
        OWLDataProperty esteSupraocupata = dataFactory.getOWLDataProperty(DATA_ESTE_SUPRAOCUPATA);
        OWLLiteral supraocupataLiteral = dataFactory.getOWLLiteral(supraocupata);
        OWLDataPropertyAssertionAxiom supraocupataAssertion = dataFactory.getOWLDataPropertyAssertionAxiom(
                esteSupraocupata, individual, supraocupataLiteral);
        manager.addAxiom(ontology, supraocupataAssertion);
    }

    private void detectSupraocupare(Camera camera, int ocupantiActuali, OWLNamedIndividual individual,
                                    OWLOntology ontology, OWLOntologyManager manager) {
        if (camera.getCapacitate() != null && ocupantiActuali > camera.getCapacitate()) {
            List<Cazare> cazari = cazareRepository.findByIdCamera(camera.getIdCamera());
            List<Integer> studentiAfectati = cazari.stream()
                    .map(Cazare::getIdStudent)
                    .toList();

            String message = String.format(
                    "CAZ 5 - Cameră supraocupată: id_camera=%d, numar=%s, capacitate=%d, ocupanți=%d, " +
                            "studenți afectați: %s",
                    camera.getIdCamera(),
                    camera.getNumarCamera(),
                    camera.getCapacitate(),
                    ocupantiActuali,
                    studentiAfectati
            );
            detectedInconsistencies.add(message);
            log.warn(message);

            OWLClass inconsistencyClass = dataFactory.getOWLClass(CLASS_INCONSISTENTA_CAMERA_SUPRAOCUPATA);
            OWLClassAssertionAxiom inconsistencyAssertion = dataFactory.getOWLClassAssertionAxiom(
                    inconsistencyClass, individual);
            manager.addAxiom(ontology, inconsistencyAssertion);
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

    public OWLNamedIndividual getCameraIndividual(Integer idCamera) {
        return cameraCache.get(idCamera);
    }

    public int getOcupantiForCamera(Integer idCamera) {
        return ocupantiPerCamera.getOrDefault(idCamera, 0);
    }

    public void clearCache() {
        cameraCache.clear();
        detectedInconsistencies.clear();
        ocupantiPerCamera.clear();
    }
}
