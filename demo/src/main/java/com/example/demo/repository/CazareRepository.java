package com.example.demo.repository;

import com.example.demo.model.Cazare;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CazareRepository extends MongoRepository<Cazare, String> {

    List<Cazare> findByStudentId(String studentId);

    List<Cazare> findByCameraId(String cameraId);

    List<Cazare> findByCameraIdAndStatus(String cameraId, Cazare.StatusCazare status);

    List<Cazare> findByStudentIdAndStatus(String studentId, Cazare.StatusCazare status);
}
