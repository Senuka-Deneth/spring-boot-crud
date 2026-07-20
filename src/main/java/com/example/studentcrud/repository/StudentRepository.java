package com.example.studentcrud.repository;

import com.example.studentcrud.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data repository for Student persistence operations.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
