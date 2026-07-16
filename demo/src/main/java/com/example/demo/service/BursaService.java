package com.example.demo.service;

import com.example.demo.model.Bursa;
import com.example.demo.repository.BursaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BursaService {

    private final BursaRepository bursaRepository;

    public List<Bursa> findAll() {
        return bursaRepository.findAll();
    }

    public Optional<Bursa> findById(String id) {
        return bursaRepository.findById(id);
    }

    public Bursa save(Bursa bursa) {
        return bursaRepository.save(bursa);
    }

    public List<Bursa> saveAll(List<Bursa> burse) {
        return bursaRepository.saveAll(burse);
    }

    public void deleteById(String id) {
        bursaRepository.deleteById(id);
    }

    public void deleteAll() {
        bursaRepository.deleteAll();
    }

    public List<Bursa> findByStudentId(String studentId) {
        return bursaRepository.findByStudentId(studentId);
    }

    public List<Bursa> findByTipBursa(Bursa.TipBursa tipBursa) {
        return bursaRepository.findByTipBursa(tipBursa);
    }
}
