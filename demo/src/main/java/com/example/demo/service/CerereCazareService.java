package com.example.demo.service;

import com.example.demo.model.CerereCazare;
import com.example.demo.repository.CerereCazareRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CerereCazareService {

    private final CerereCazareRepository cerereCazareRepository;

    public List<CerereCazare> findAll() {
        return cerereCazareRepository.findAll();
    }

    public Optional<CerereCazare> findById(String id) {
        return cerereCazareRepository.findById(id);
    }

    public CerereCazare save(CerereCazare cerere) {
        return cerereCazareRepository.save(cerere);
    }

    public List<CerereCazare> saveAll(List<CerereCazare> cereri) {
        return cerereCazareRepository.saveAll(cereri);
    }

    public void deleteById(String id) {
        cerereCazareRepository.deleteById(id);
    }

    public void deleteAll() {
        cerereCazareRepository.deleteAll();
    }

    public List<CerereCazare> findByStudentId(String studentId) {
        return cerereCazareRepository.findByStudentId(studentId);
    }

    public List<CerereCazare> findByStatus(CerereCazare.StatusCerere status) {
        return cerereCazareRepository.findByStatus(status);
    }
}
