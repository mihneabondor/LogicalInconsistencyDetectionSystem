package com.example.demo.service;

import com.example.demo.model.ContBiblioteca;
import com.example.demo.repository.ContBibliotecaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ContBibliotecaService {

    private final ContBibliotecaRepository contBibliotecaRepository;

    public List<ContBiblioteca> findAll() {
        return contBibliotecaRepository.findAll();
    }

    public Optional<ContBiblioteca> findById(String id) {
        return contBibliotecaRepository.findById(id);
    }

    public ContBiblioteca save(ContBiblioteca cont) {
        return contBibliotecaRepository.save(cont);
    }

    public List<ContBiblioteca> saveAll(List<ContBiblioteca> conturi) {
        return contBibliotecaRepository.saveAll(conturi);
    }

    public void deleteById(String id) {
        contBibliotecaRepository.deleteById(id);
    }

    public void deleteAll() {
        contBibliotecaRepository.deleteAll();
    }

    public Optional<ContBiblioteca> findByStudentId(String studentId) {
        return contBibliotecaRepository.findByStudentId(studentId);
    }

    public List<ContBiblioteca> findByStatus(ContBiblioteca.StatusCont status) {
        return contBibliotecaRepository.findByStatus(status);
    }
}
