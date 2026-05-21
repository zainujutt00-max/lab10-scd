package com.mycompany.sms;

import com.mycompany.sms.controller.StudentController;
import com.mycompany.sms.model.Student;
import com.mycompany.sms.service.StudentService;
import com.mycompany.sms.view.StudentView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.awt.event.ActionEvent;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class ControllerFullTest {
    private StudentView view;
    private StudentService service;
    private StudentController controller;

    @BeforeEach
    void setUp() {
        view = mock(StudentView.class);
        service = mock(StudentService.class);
        controller = new StudentController(view, service);
    }

    @Test
    void testAddAction() throws SQLException {
        when(view.getIdText()).thenReturn("1");
        when(view.getNameText()).thenReturn("Ali");
        when(view.getAgeText()).thenReturn("20");
        when(view.getEmailText()).thenReturn("ali@gmail.com");
        when(service.addStudent(any(Student.class))).thenReturn(true);

        controller.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "Add"));

        verify(service).addStudent(any(Student.class));
        verify(view).showMessage("Student added successfully!");
    }

    @Test
    void testUpdateAction() throws SQLException {
        when(view.getIdText()).thenReturn("1");
        when(view.getNameText()).thenReturn("Ali Updated");
        when(view.getAgeText()).thenReturn("21");
        when(view.getEmailText()).thenReturn("ali@gmail.com");
        when(service.updateStudent(any(Student.class))).thenReturn(true);

        controller.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "Update"));

        verify(service).updateStudent(any(Student.class));
        verify(view).showMessage("Student updated successfully!");
    }

    @Test
    void testDeleteAction() throws SQLException {
        when(view.getIdText()).thenReturn("1");
        when(service.deleteStudent(1)).thenReturn(true);

        controller.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "Delete"));

        verify(service).deleteStudent(1);
        verify(view).showMessage("Student deleted successfully!");
    }

    @Test
    void testSearchAction() throws SQLException {
        when(view.getIdText()).thenReturn("1");
        Student s = new Student(1, "Ali", 20, "ali@gmail.com");
        when(service.searchStudent(1)).thenReturn(s);

        controller.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "Search"));

        verify(view).setFields(1, "Ali", 20, "ali@gmail.com");
    }

    @Test
    void testViewAllAction() throws SQLException {
        List<Student> list = new ArrayList<>();
        list.add(new Student(1, "Ali", 20, "ali@gmail.com"));
        when(service.getAllStudents()).thenReturn(list);

        controller.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "View All"));

        verify(view).clearTable();
        verify(view).addTableData(any(Object[].class));
    }

    @Test
    void testInvalidInputHandling() {
        when(view.getIdText()).thenReturn("abc"); // Invalid ID
        
        controller.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "Add"));
        
        verify(view).showError("ID and Age must be numeric");
    }
}
