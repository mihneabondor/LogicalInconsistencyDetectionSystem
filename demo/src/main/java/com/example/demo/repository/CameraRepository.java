package com.example.demo.repository;

import com.example.demo.model.Camera;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CameraRepository extends MongoRepository<Camera, String> {

    Optional<Camera> findByIdCamera(Integer idCamera);

    Optional<Camera> findByNumarCamera(String numarCamera);
}
