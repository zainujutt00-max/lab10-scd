package com.mycompany.sms;

import com.mycompany.sms.model.Student;
import com.mycompany.sms.repository.StudentRepository;
import com.mycompany.sms.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class StudentServiceTest {

    private StudentRepository repository;
    private StudentService service;

    @BeforeEach
    void setUp() {
        repository = mock(StudentRepository.class);
        service = new StudentService(repository);
    }

    @Test
    void testAddStudent() throws SQLException {
        Student s = new Student(1, "Ali", 20, "ali@gmail.com");
        when(repository.addStudent(s)).thenReturn(true);
        assertTrue(service.addStudent(s));
        verify(repository).addStudent(s);
    }

    @Test
    void testUpdateStudent() throws SQLException {
        Student s = new Student(1, "Ali", 20, "ali@gmail.com");
        when(repository.updateStudent(s)).thenReturn(true);
        assertTrue(service.updateStudent(s));
        verify(repository).updateStudent(s);
    }

    @Test
    void testDeleteStudent() throws SQLException {
        when(repository.deleteStudent(1)).thenReturn(true);
        assertTrue(service.deleteStudent(1));
        verify(repository).deleteStudent(1);
    }

    @Test
    void testSearchStudent() throws SQLException {
        Student s = new Student(1, "Ali", 20, "ali@gmail.com");
        when(repository.getStudent(1)).thenReturn(s);
        assertEquals(s, service.searchStudent(1));
        verify(repository).getStudent(1);
    }

    @Test
    void testGetAllStudents() throws SQLException {
        List<Student> students = Arrays.asList(new Student(1, "Ali", 20, "ali@gmail.com"));
        when(repository.getAllStudents()).thenReturn(students);
        assertEquals(students, service.getAllStudents());
        verify(repository).getAllStudents();
    }
    
    @Test
    void testAddStudentException() throws SQLException {
        Student s = new Student(1, "Ali", 20, "ali@gmail.com");
        when(repository.addStudent(s)).thenThrow(new SQLException("DB Error"));
        assertThrows(SQLException.class, () -> service.addStudent(s));
    }
}
