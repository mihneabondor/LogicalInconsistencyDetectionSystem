package com.example.demo.repository;

import com.example.demo.model.Cazare;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CazareRepository extends MongoRepository<Cazare, String> {

    List<Cazare> findByIdStudent(Integer idStudent);

    List<Cazare> findByIdCamera(Integer idCamera);

    List<Cazare> findByIdCameraAndStatusCazare(Integer idCamera, String statusCazare);

    List<Cazare> findByIdStudentAndStatusCazare(Integer idStudent, String statusCazare);
}
