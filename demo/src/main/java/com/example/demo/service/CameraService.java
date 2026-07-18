package com.example.demo.service;

import com.example.demo.model.Camera;
import com.example.demo.repository.CameraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CameraService {

    private final CameraRepository cameraRepository;

    public List<Camera> findAll() {
        return cameraRepository.findAll();
    }

    public Optional<Camera> findById(String id) {
        return cameraRepository.findById(id);
    }

    public Optional<Camera> findByIdCamera(Integer idCamera) {
        return cameraRepository.findByIdCamera(idCamera);
    }

    public Camera save(Camera camera) {
        return cameraRepository.save(camera);
    }

    public List<Camera> saveAll(List<Camera> camere) {
        return cameraRepository.saveAll(camere);
    }

    public void deleteById(String id) {
        cameraRepository.deleteById(id);
    }

    public void deleteAll() {
        cameraRepository.deleteAll();
    }

    public Optional<Camera> findByNumarCamera(String numarCamera) {
        return cameraRepository.findByNumarCamera(numarCamera);
    }
}
