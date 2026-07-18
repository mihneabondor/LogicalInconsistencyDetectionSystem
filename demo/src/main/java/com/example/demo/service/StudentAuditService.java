package com.example.demo.service;

import com.example.demo.model.StudentAudit;
import com.example.demo.repository.StudentAuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentAuditService {

    private final StudentAuditRepository studentAuditRepository;

    public List<StudentAudit> findAll() {
        return studentAuditRepository.findAll();
    }

    public Optional<StudentAudit> findById(String id) {
        return studentAuditRepository.findById(id);
    }

    public StudentAudit save(StudentAudit audit) {
        return studentAuditRepository.save(audit);
    }

    public List<StudentAudit> saveAll(List<StudentAudit> audits) {
        return studentAuditRepository.saveAll(audits);
    }

    public void deleteById(String id) {
        studentAuditRepository.deleteById(id);
    }

    public void deleteAll() {
        studentAuditRepository.deleteAll();
    }

    public List<StudentAudit> findByIdStudent(Integer idStudent) {
        return studentAuditRepository.findByIdStudent(idStudent);
    }

    public List<StudentAudit> findByAnAcademic(String anAcademic) {
        return studentAuditRepository.findByAnAcademic(anAcademic);
    }

    public List<StudentAudit> findByIdStudentAndAnStudiu(Integer idStudent, Integer anStudiu) {
        return studentAuditRepository.findByIdStudentAndAnStudiu(idStudent, anStudiu);
    }
}
