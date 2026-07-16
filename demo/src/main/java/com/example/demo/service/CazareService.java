package com.example.demo.service;

import com.example.demo.model.Cazare;
import com.example.demo.repository.CazareRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CazareService {

    private final CazareRepository cazareRepository;

    public List<Cazare> findAll() {
        return cazareRepository.findAll();
    }

    public Optional<Cazare> findById(String id) {
        return cazareRepository.findById(id);
    }

    public Cazare save(Cazare cazare) {
        return cazareRepository.save(cazare);
    }

    public List<Cazare> saveAll(List<Cazare> cazari) {
        return cazareRepository.saveAll(cazari);
    }

    public void deleteById(String id) {
        cazareRepository.deleteById(id);
    }

    public void deleteAll() {
        cazareRepository.deleteAll();
    }

    public List<Cazare> findByStudentId(String studentId) {
        return cazareRepository.findByStudentId(studentId);
    }

    public List<Cazare> findByCameraId(String cameraId) {
        return cazareRepository.findByCameraId(cameraId);
    }

    public List<Cazare> findActiveByCameraId(String cameraId) {
        return cazareRepository.findByCameraIdAndStatus(cameraId, Cazare.StatusCazare.ACTIV);
    }

    public List<Cazare> findActiveByStudentId(String studentId) {
        return cazareRepository.findByStudentIdAndStatus(studentId, Cazare.StatusCazare.ACTIV);
    }
}
