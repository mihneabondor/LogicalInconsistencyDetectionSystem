package com.example.demo.repository;

import com.example.demo.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends MongoRepository<Student, String> {

    List<Student> findByStatusAcademic(Student.StatusAcademic statusAcademic);

    List<Student> findByAnStudiuCurent(Integer anStudiuCurent);

    List<Student> findByMedieGeneralaGreaterThanEqual(Double medie);
}
