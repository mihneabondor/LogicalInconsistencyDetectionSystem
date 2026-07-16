package com.example.demo.service;

import com.example.demo.model.ImprumutBiblioteca;
import com.example.demo.repository.ImprumutBibliotecaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ImprumutBibliotecaService {

    private final ImprumutBibliotecaRepository imprumutBibliotecaRepository;

    public List<ImprumutBiblioteca> findAll() {
        return imprumutBibliotecaRepository.findAll();
    }

    public Optional<ImprumutBiblioteca> findById(String id) {
        return imprumutBibliotecaRepository.findById(id);
    }

    public ImprumutBiblioteca save(ImprumutBiblioteca imprumut) {
        return imprumutBibliotecaRepository.save(imprumut);
    }

    public List<ImprumutBiblioteca> saveAll(List<ImprumutBiblioteca> imprumuturi) {
        return imprumutBibliotecaRepository.saveAll(imprumuturi);
    }

    public void deleteById(String id) {
        imprumutBibliotecaRepository.deleteById(id);
    }

    public void deleteAll() {
        imprumutBibliotecaRepository.deleteAll();
    }

    public List<ImprumutBiblioteca> findByStudentId(String studentId) {
        return imprumutBibliotecaRepository.findByStudentId(studentId);
    }

    public List<ImprumutBiblioteca> findActiveLoans() {
        return imprumutBibliotecaRepository.findByDataReturnareIsNull();
    }

    public List<ImprumutBiblioteca> findActiveLoansByStudentId(String studentId) {
        return imprumutBibliotecaRepository.findByStudentIdAndDataReturnareIsNull(studentId);
    }
}
