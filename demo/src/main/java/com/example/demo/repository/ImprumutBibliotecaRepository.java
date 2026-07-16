package com.example.demo.repository;

import com.example.demo.model.ImprumutBiblioteca;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ImprumutBibliotecaRepository extends MongoRepository<ImprumutBiblioteca, String> {

    List<ImprumutBiblioteca> findByStudentId(String studentId);

    List<ImprumutBiblioteca> findByDataReturnareIsNull();

    List<ImprumutBiblioteca> findByStudentIdAndDataReturnareIsNull(String studentId);
}
