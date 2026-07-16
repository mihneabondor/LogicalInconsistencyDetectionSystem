package com.example.demo.repository;

import com.example.demo.model.Bursa;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BursaRepository extends MongoRepository<Bursa, String> {

    List<Bursa> findByStudentId(String studentId);

    List<Bursa> findByTipBursa(Bursa.TipBursa tipBursa);

    List<Bursa> findByStudentIdAndTipBursa(String studentId, Bursa.TipBursa tipBursa);
}
