package com.example.demo.repository;

import com.example.demo.model.StudentAudit;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentAuditRepository extends MongoRepository<StudentAudit, String> {

    List<StudentAudit> findByStudentId(String studentId);

    List<StudentAudit> findByAnAcademic(String anAcademic);

    List<StudentAudit> findByStudentIdAndAnStudiu(String studentId, Integer anStudiu);
}
