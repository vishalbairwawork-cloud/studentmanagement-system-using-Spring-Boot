package com.cwm.studentmanagement.service.impl;

import com.cwm.studentmanagement.dto.StudentDto;
import com.cwm.studentmanagement.model.Student;
import com.cwm.studentmanagement.repository.StudentRepository;
import com.cwm.studentmanagement.service.StudentService;
import org.springframework.stereotype.Service;
import com.cwm.studentmanagement.exception.ResourceNotFoundException;

import java.util.List;

/**
 * Contains the actual business logic for Student CRUD operations.
 */
// Registers this class as a Spring-managed service component.
@Service
public class StudentServiceImpl implements StudentService {

    // Repository used to save and retrieve Student records from MySQL.
    private final StudentRepository studentRepository;

    // Constructor injection gives this service access to the repository.
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Converts the DTO received from the API into an entity,
     * saves it in MySQL, and returns the saved data as a DTO.
     */
    @Override
    public StudentDto createStudent(StudentDto studentDto) {

        // Convert API data (DTO) into database data (entity).
        Student student = new Student(
                studentDto.getFirstName(),
                studentDto.getLastName(),
                studentDto.getEmail());

        // save() inserts the student and returns it with its generated ID.
        Student savedStudent = studentRepository.save(student);

        // Convert the saved entity back into data safe to return from the API.
        return new StudentDto(
                savedStudent.getId(),
                savedStudent.getFirstName(),
                savedStudent.getLastName(),
                savedStudent.getEmail());
    }

    // These methods are required by StudentService.
    /**
     * Retrieves every student from MySQL and converts each entity to a DTO.
     */
    @Override
    public List<StudentDto> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(student -> new StudentDto(
                        student.getId(),
                        student.getFirstName(),
                        student.getLastName(),
                        student.getEmail()))
                .toList();
    }

    /**
     * Retrieves one student by ID.
     * Throws ResourceNotFoundException when that ID does not exist.
     */
    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with id: " + id));

        return new StudentDto(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail());
    }

    /**
     * Updates an existing student using the data received from the API.
     */
    @Override
    public StudentDto updateStudent(Long id, StudentDto studentDto) {

        // First confirm that the student exists.
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with id: " + id));

        // Copy the new API values onto the existing database entity.
        existingStudent.setFirstName(studentDto.getFirstName());
        existingStudent.setLastName(studentDto.getLastName());
        existingStudent.setEmail(studentDto.getEmail());

        // save() updates the row because existingStudent already has an ID.
        Student updatedStudent = studentRepository.save(existingStudent);

        // Return the updated data in DTO form.
        return new StudentDto(
                updatedStudent.getId(),
                updatedStudent.getFirstName(),
                updatedStudent.getLastName(),
                updatedStudent.getEmail());
    }

    /**
     * Deletes a student after confirming that the ID exists.
     */
    @Override
    public void deleteStudent(Long id) {

        // Prevents a vague error by checking for the student first.
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with id: " + id));

        // Deletes that student's row from the students table.
        studentRepository.delete(student);
    }
}