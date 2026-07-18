package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Optional<Student> findById(String id) {
        return studentRepository.findById(id);
    }

    public Optional<Student> findByIdStudent(Integer idStudent) {
        return studentRepository.findByIdStudent(idStudent);
    }

    public Student save(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> saveAll(List<Student> students) {
        return studentRepository.saveAll(students);
    }

    public void deleteById(String id) {
        studentRepository.deleteById(id);
    }

    public void deleteAll() {
        studentRepository.deleteAll();
    }

    public List<Student> findByStatusAcademic(String status) {
        return studentRepository.findByStatusAcademic(status);
    }

    public List<Student> findByAnStudiu(Integer an) {
        return studentRepository.findByAnStudiu(an);
    }

    public List<Student> findByMedieGreaterThanEqual(Double medie) {
        return studentRepository.findByMedieGreaterThanEqual(medie);
    }

    public List<Student> findByMedieLessThan(Double medie) {
        return studentRepository.findByMedieLessThan(medie);
    }
}
