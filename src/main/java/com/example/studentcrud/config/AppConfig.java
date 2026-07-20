package com.example.studentcrud.config;

import com.example.studentcrud.model.Student;
import com.example.studentcrud.service.StudentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Application configuration beans.
 * Seeds a sample student so the API is easy to try immediately after startup.
 */
@Configuration
public class AppConfig {

    @Bean
    CommandLineRunner seedSampleData(StudentService studentService) {
        return args -> {
            if (studentService.findAll().isEmpty()) {
                studentService.create(new Student(
                        "Senuka Deneth",
                        "nimsaradgsd.24@uom.lk",
                        "Software Engineering"));
            }
        };
    }
}
