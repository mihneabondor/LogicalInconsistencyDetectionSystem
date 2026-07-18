package com.example.demo.service;

import com.example.demo.model.TaxaCamin;
import com.example.demo.repository.TaxaCaminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TaxaCaminService {

    private final TaxaCaminRepository taxaCaminRepository;

    public List<TaxaCamin> findAll() {
        return taxaCaminRepository.findAll();
    }

    public Optional<TaxaCamin> findById(String id) {
        return taxaCaminRepository.findById(id);
    }

    public TaxaCamin save(TaxaCamin taxa) {
        return taxaCaminRepository.save(taxa);
    }

    public List<TaxaCamin> saveAll(List<TaxaCamin> taxe) {
        return taxaCaminRepository.saveAll(taxe);
    }

    public void deleteById(String id) {
        taxaCaminRepository.deleteById(id);
    }

    public void deleteAll() {
        taxaCaminRepository.deleteAll();
    }

    public List<TaxaCamin> findByIdStudent(Integer idStudent) {
        return taxaCaminRepository.findByIdStudent(idStudent);
    }

    public List<TaxaCamin> findWithDebt() {
        return taxaCaminRepository.findBySumaRestantaGreaterThan(0.0);
    }
}
