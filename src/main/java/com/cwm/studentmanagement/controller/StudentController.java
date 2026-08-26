package com.cwm.studentmanagement.controller;

import com.cwm.studentmanagement.dto.StudentDto;
import com.cwm.studentmanagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Receives HTTP requests for student operations and returns API responses.
 */
// Makes this class a REST API controller; returned objects become JSON.
@RestController
// Every URL in this class begins with /api/students.
@RequestMapping("/api/students")
public class StudentController {

    // The controller asks the service to do the actual work.
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * POST /api/students
     * Creates a new student.
     */
    @PostMapping
    public ResponseEntity<StudentDto> createStudent(
            // Reads JSON from the request and validates it using StudentDto rules.
            @Valid @RequestBody StudentDto studentDto
    ) {
        StudentDto savedStudent = studentService.createStudent(studentDto);

        // Returns HTTP 201 Created along with the saved student data.
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    /**
     * GET /api/students
     * Returns all students.
     */
    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    /**
     * GET /api/students/{id}
     * Returns one student, for example: /api/students/1
     */
    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(
            // Reads the ID from the URL.
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    /**
     * PUT /api/students/{id}
     * Updates an existing student.
     */
    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentDto studentDto
    ) {
        return ResponseEntity.ok(studentService.updateStudent(id, studentDto));
    }

    /**
     * DELETE /api/students/{id}
     * Deletes a student.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);

        // HTTP 204 means the request succeeded and there is no response body.
        return ResponseEntity.noContent().build();
    }
}