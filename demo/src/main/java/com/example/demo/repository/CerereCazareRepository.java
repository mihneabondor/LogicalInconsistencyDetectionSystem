package com.example.demo.repository;

import com.example.demo.model.CerereCazare;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CerereCazareRepository extends MongoRepository<CerereCazare, String> {

    List<CerereCazare> findByIdStudent(Integer idStudent);

    List<CerereCazare> findByStatusCerere(String statusCerere);

    List<CerereCazare> findByIdStudentAndStatusCerere(Integer idStudent, String statusCerere);
}
