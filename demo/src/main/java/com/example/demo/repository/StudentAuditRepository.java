package com.example.demo.repository;

import com.example.demo.model.StudentAudit;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentAuditRepository extends MongoRepository<StudentAudit, String> {

    List<StudentAudit> findByIdStudent(Integer idStudent);

    List<StudentAudit> findByAnAcademic(String anAcademic);

    List<StudentAudit> findByIdStudentAndAnStudiu(Integer idStudent, Integer anStudiu);
}
