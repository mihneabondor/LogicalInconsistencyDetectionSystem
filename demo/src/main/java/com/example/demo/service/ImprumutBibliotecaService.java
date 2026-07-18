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

    public List<ImprumutBiblioteca> findByIdStudent(Integer idStudent) {
        return imprumutBibliotecaRepository.findByIdStudent(idStudent);
    }

    public List<ImprumutBiblioteca> findActiveLoans() {
        return imprumutBibliotecaRepository.findByDataReturIsNull();
    }

    public List<ImprumutBiblioteca> findActiveLoansByIdStudent(Integer idStudent) {
        return imprumutBibliotecaRepository.findByIdStudentAndDataReturIsNull(idStudent);
    }

    public List<ImprumutBiblioteca> findReturnsWithoutLoans() {
        return imprumutBibliotecaRepository.findByDataImprumutIsNullAndDataReturIsNotNull();
    }
}
