package com.mycompany.sms;

import com.mycompany.sms.model.Student;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentModelTest {

    @Test
    void testStudentGettersAndSetters() {
        Student student = new Student(1, "Ali", 20, "ali@gmail.com");
        
        assertEquals(1, student.getId());
        assertEquals("Ali", student.getName());
        assertEquals(20, student.getAge());
        assertEquals("ali@gmail.com", student.getEmail());
        
        student.setId(2);
        student.setName("Hamza");
        student.setAge(22);
        student.setEmail("hamza@gmail.com");
        
        assertEquals(2, student.getId());
        assertEquals("Hamza", student.getName());
        assertEquals(22, student.getAge());
        assertEquals("hamza@gmail.com", student.getEmail());
    }

    @Test
    void testStudentConstructor() {
        Student student = new Student(1, "Ali", 20, "ali@gmail.com");
        assertNotNull(student);
    }
}
