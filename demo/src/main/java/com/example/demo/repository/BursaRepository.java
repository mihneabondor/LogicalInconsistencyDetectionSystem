package com.example.demo.repository;

import com.example.demo.model.Bursa;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BursaRepository extends MongoRepository<Bursa, String> {

    List<Bursa> findByIdStudent(Integer idStudent);

    List<Bursa> findByTipBursa(String tipBursa);

    List<Bursa> findByIdStudentAndTipBursa(Integer idStudent, String tipBursa);
}
