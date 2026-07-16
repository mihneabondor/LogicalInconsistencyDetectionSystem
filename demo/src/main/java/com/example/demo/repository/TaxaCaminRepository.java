package com.example.demo.repository;

import com.example.demo.model.TaxaCamin;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaxaCaminRepository extends MongoRepository<TaxaCamin, String> {

    List<TaxaCamin> findByStudentId(String studentId);

    List<TaxaCamin> findBySumaRestantaGreaterThan(Double suma);
}
