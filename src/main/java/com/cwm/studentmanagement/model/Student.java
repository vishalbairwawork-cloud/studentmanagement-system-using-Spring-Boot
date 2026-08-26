package com.cwm.studentmanagement.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Represents one student record in the database.
 * Hibernate maps this class to the {@code students} table.
 */
// Tells JPA/Hibernate that this Java class must be stored as a database entity.
@Entity
// Chooses the database table name instead of relying on Hibernate's default name.
@Table(name = "students")
public class Student {

    /** Primary key generated automatically by MySQL for each new student. */
    // Marks this field as the unique primary key of the students table.
    @Id
    // Lets MySQL generate the next ID automatically when a student is saved.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Student's required first name. */
    // Makes this database column required; it cannot contain NULL.
    @Column(nullable = false)
    private String firstName;

    /** Student's required last name. */
    // Makes this database column required; it cannot contain NULL.
    @Column(nullable = false)
    private String lastName;

    /** Required, unique email address used to identify a student. */
    // Requires an email and prevents multiple students from using the same one.
    @Column(nullable = false, unique = true)
    private String email;

    /** Required by JPA/Hibernate when it creates an object from a database row. */
    public Student() {
    }

    /** Creates a new student before MySQL assigns the ID. */
    public Student(String firstName, String lastName, String email) {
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
