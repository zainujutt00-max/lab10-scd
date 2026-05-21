package com.mycompany.sms.service;

import com.mycompany.sms.model.Student;
import com.mycompany.sms.repository.StudentRepository;

import java.sql.SQLException;
import java.util.List;

public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public boolean addStudent(Student student) throws SQLException {
        validateStudent(student);
        return repository.addStudent(student);
    }

    public boolean updateStudent(Student student) throws SQLException {
        validateStudent(student);
        return repository.updateStudent(student);
    }

    public boolean deleteStudent(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }
        return repository.deleteStudent(id);
    }

    public Student searchStudent(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }
        return repository.getStudent(id);
    }

    public List<Student> getAllStudents() throws SQLException {
        return repository.getAllStudents();
    }

    private void validateStudent(Student student) {
        if (student == null) {
            throw new NullPointerException("Student cannot be null");
        }
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (student.getAge() < 0 || student.getAge() > 150) {
            throw new IllegalArgumentException("Invalid age");
        }
        if (student.getEmail() == null || !student.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }
        if (student.getId() <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }
    }
}
