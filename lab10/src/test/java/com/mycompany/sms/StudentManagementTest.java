package com.mycompany.sms;

import com.mycompany.sms.model.Student;
import com.mycompany.sms.repository.StudentRepository;
import com.mycompany.sms.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StudentManagementTest {

    private StudentRepository repository;
    private StudentService service;
    private Student student;

    @BeforeEach
    void setUp() {
        repository = new StudentRepository() {
            @Override
            public boolean addStudent(Student s) throws SQLException { return true; }
            @Override
            public boolean updateStudent(Student s) throws SQLException { return true; }
            @Override
            public boolean deleteStudent(int id) throws SQLException { return true; }
            @Override
            public Student getStudent(int id) throws SQLException { return student; }
            @Override
            public List<Student> getAllStudents() throws SQLException { return new ArrayList<>(); }
        };
        service = new StudentService(repository);
        student = new Student(1, "Ali", 20, "ali@gmail.com");
    }

    // --- Student Model Tests (Increases Model Coverage) ---
    @Test
    void testStudentModel() {
        Student s = new Student();
        s.setId(101);
        s.setName("Test");
        s.setAge(25);
        s.setEmail("test@email.com");

        assertEquals(101, s.getId());
        assertEquals("Test", s.getName());
        assertEquals(25, s.getAge());
        assertEquals("test@email.com", s.getEmail());
        assertNotNull(s.toString());
    }

    // --- Student Service Tests (Increases Service Coverage) ---
    @Test
    void testServiceValidations() throws SQLException {
        // Valid add
        assertTrue(service.addStudent(student));
        
        // Invalid names
        assertThrows(IllegalArgumentException.class, () -> service.addStudent(new Student(1, null, 20, "a@b.com")));
        assertThrows(IllegalArgumentException.class, () -> service.addStudent(new Student(1, "", 20, "a@b.com")));
        assertThrows(IllegalArgumentException.class, () -> service.addStudent(new Student(1, "  ", 20, "a@b.com")));

        // Invalid ages
        assertThrows(IllegalArgumentException.class, () -> service.addStudent(new Student(1, "Ali", -1, "a@b.com")));
        assertThrows(IllegalArgumentException.class, () -> service.addStudent(new Student(1, "Ali", 151, "a@b.com")));

        // Invalid emails
        assertThrows(IllegalArgumentException.class, () -> service.addStudent(new Student(1, "Ali", 20, null)));
        assertThrows(IllegalArgumentException.class, () -> service.addStudent(new Student(1, "Ali", 20, "invalidemail")));

        // Invalid IDs
        assertThrows(IllegalArgumentException.class, () -> service.addStudent(new Student(0, "Ali", 20, "a@b.com")));
        assertThrows(IllegalArgumentException.class, () -> service.addStudent(new Student(-5, "Ali", 20, "a@b.com")));
    }

    @Test
    void testServiceCRUD() throws SQLException {
        assertTrue(service.updateStudent(student));
        assertTrue(service.deleteStudent(1));
        assertThrows(IllegalArgumentException.class, () -> service.deleteStudent(0));
        
        assertNotNull(service.searchStudent(1));
        assertThrows(IllegalArgumentException.class, () -> service.searchStudent(0));
        
        assertNotNull(service.getAllStudents());
    }
}
