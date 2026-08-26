package com.cwm.studentmanagement.service;

import com.cwm.studentmanagement.dto.StudentDto;

import java.util.List;

/**
 * Defines the Student CRUD operations available to the controller.
 */
public interface StudentService {

    // Creates a student and returns the saved student data.
    StudentDto createStudent(StudentDto studentDto);

    // Returns every student from the database.
    List<StudentDto> getAllStudents();

    // Returns one student using its ID.
    StudentDto getStudentById(Long id);

    // Updates the student with the given ID.
    StudentDto updateStudent(Long id, StudentDto studentDto);

    // Deletes the student with the given ID.
    void deleteStudent(Long id);
}