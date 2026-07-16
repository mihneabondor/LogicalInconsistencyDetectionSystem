package com.example.demo.repository;

import com.example.demo.model.ContBiblioteca;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContBibliotecaRepository extends MongoRepository<ContBiblioteca, String> {

    Optional<ContBiblioteca> findByStudentId(String studentId);

    List<ContBiblioteca> findByStatus(ContBiblioteca.StatusCont status);
}
