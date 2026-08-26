package com.cwm.studentmanagement.repository;

import com.cwm.studentmanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Provides database operations for Student entities.
 * JpaRepository already includes save, findAll, findById, and deleteById.
 */
public interface StudentRepository extends JpaRepository<Student, Long> {

}