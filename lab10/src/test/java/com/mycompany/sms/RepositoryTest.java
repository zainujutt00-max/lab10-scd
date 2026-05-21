package com.mycompany.sms;

import com.mycompany.sms.model.Student;
import com.mycompany.sms.repository.StudentRepository;
import com.mycompany.sms.util.DBConnection;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;

public class RepositoryTest {

    private Connection conn;
    private StudentRepository repository;
    private MockedStatic<DBConnection> mockedDb;

    @BeforeEach
    void setUp() throws SQLException {
        // Setup H2 in-memory database - use DB_CLOSE_DELAY=-1 to keep it alive
        conn = DriverManager.getConnection("jdbc:h2:mem:testdb;MODE=MySQL;DB_CLOSE_DELAY=-1", "sa", "");
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS students (id INT PRIMARY KEY, name VARCHAR(100), age INT, email VARCHAR(100))");
            stmt.execute("DELETE FROM students"); // Clean up for each test
        }
        
        repository = new StudentRepository();
        
        // Mock DBConnection to return a connection to the same H2 database
        mockedDb = mockStatic(DBConnection.class);
        mockedDb.when(DBConnection::getConnection).thenAnswer(inv -> 
            DriverManager.getConnection("jdbc:h2:mem:testdb;MODE=MySQL", "sa", "")
        );
    }


    @AfterEach
    void tearDown() throws SQLException {
        if (mockedDb != null) {
            mockedDb.close();
        }
        if (conn != null) {
            conn.close();
        }
    }

    @Test
    void testCRUDOperations() throws SQLException {
        Student s = new Student(1, "Ali", 20, "ali@gmail.com");
        
        // Test Add
        assertTrue(repository.addStudent(s));
        
        // Test Get
        Student found = repository.getStudent(1);
        assertEquals("Ali", found.getName());
        
        // Test Update
        s.setName("Ali Updated");
        assertTrue(repository.updateStudent(s));
        assertEquals("Ali Updated", repository.getStudent(1).getName());
        
        // Test Get All
        List<Student> all = repository.getAllStudents();
        assertEquals(1, all.size());
        
        // Test Delete
        assertTrue(repository.deleteStudent(1));
        assertNull(repository.getStudent(1));
    }
}
