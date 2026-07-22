package com.example.demo.config;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DatabaseInitializer {

    @Bean
    public CommandLineRunner verifyDatabase(StudentService studentService) {
        return args -> {
            List<Student> students = studentService.findAll();
        };
    }
}
