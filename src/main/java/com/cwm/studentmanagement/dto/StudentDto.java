package com.cwm.studentmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class StudentDto {

    private Long id;

    // Requires a non-empty first name in API requests.
    @NotBlank(message = "First name is required")
    private String firstName;

    // Requires a non-empty last name in API requests.
    @NotBlank(message = "Last name is required")
    private String lastName;

    // Requires a valid email address in API requests.
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    public StudentDto() {
    }

    public StudentDto(Long id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}