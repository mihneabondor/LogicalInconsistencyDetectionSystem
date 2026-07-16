package com.example.demo.repository;

import com.example.demo.model.CerereCazare;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CerereCazareRepository extends MongoRepository<CerereCazare, String> {

    List<CerereCazare> findByStudentId(String studentId);

    List<CerereCazare> findByStatus(CerereCazare.StatusCerere status);

    List<CerereCazare> findByStudentIdAndStatus(String studentId, CerereCazare.StatusCerere status);
}
