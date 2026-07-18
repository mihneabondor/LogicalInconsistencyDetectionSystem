package com.example.demo.repository;

import com.example.demo.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends MongoRepository<Student, String> {

    Optional<Student> findByIdStudent(Integer idStudent);

    List<Student> findByStatusAcademic(String statusAcademic);

    List<Student> findByAnStudiu(Integer anStudiu);

    List<Student> findByMedieGreaterThanEqual(Double medie);

    List<Student> findByMedieLessThan(Double medie);
}
