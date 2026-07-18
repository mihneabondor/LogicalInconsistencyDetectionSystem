package com.example.demo.config;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class DatabaseInitializer {

    @Bean
    public CommandLineRunner verifyDatabase(StudentService studentService) {
        return args -> {
            List<Student> students = studentService.findAll();
            log.info("Conectat la baza de date 'test'. Numar de studenti: {}", students.size());
        };
    }
}
