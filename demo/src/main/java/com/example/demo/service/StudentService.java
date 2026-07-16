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

    public List<Student> findByStatusAcademic(Student.StatusAcademic status) {
        return studentRepository.findByStatusAcademic(status);
    }

    public List<Student> findByAnStudiuCurent(Integer an) {
        return studentRepository.findByAnStudiuCurent(an);
    }

    public List<Student> findByMedieGeneralaGreaterThanEqual(Double medie) {
        return studentRepository.findByMedieGeneralaGreaterThanEqual(medie);
    }
}
