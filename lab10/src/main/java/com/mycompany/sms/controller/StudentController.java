package com.mycompany.sms.controller;

import com.mycompany.sms.model.Student;
import com.mycompany.sms.service.StudentService;
import com.mycompany.sms.view.StudentView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;

public class StudentController implements ActionListener {
    private final StudentView view;
    private final StudentService service;

    public StudentController(StudentView view, StudentService service) {
        this.view = view;
        this.service = service;
        this.view.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        try {
            switch (command) {
                case "Add" -> handleAdd();
                case "Update" -> handleUpdate();
                case "Delete" -> handleDelete();
                case "Search" -> handleSearch();
                case "View All" -> handleViewAll();
            }
        } catch (Exception ex) {
            view.showError(ex.getMessage());
        }
    }

    private void handleAdd() throws SQLException {
        Student student = getStudentFromFields();
        if (service.addStudent(student)) {
            view.showMessage("Student added successfully!");
            view.clearFields();
            handleViewAll();
        }
    }

    private void handleUpdate() throws SQLException {
        Student student = getStudentFromFields();
        if (service.updateStudent(student)) {
            view.showMessage("Student updated successfully!");
            handleViewAll();
        }
    }

    private void handleDelete() throws SQLException {
        int id = Integer.parseInt(view.getIdText());
        if (service.deleteStudent(id)) {
            view.showMessage("Student deleted successfully!");
            view.clearFields();
            handleViewAll();
        }
    }

    private void handleSearch() throws SQLException {
        int id = Integer.parseInt(view.getIdText());
        Student student = service.searchStudent(id);
        if (student != null) {
            view.setFields(student.getId(), student.getName(), student.getAge(), student.getEmail());
            view.clearTable();
            view.addTableData(new Object[]{student.getId(), student.getName(), student.getAge(), student.getEmail()});
        } else {
            view.showMessage("Student not found!");
        }
    }

    private void handleViewAll() throws SQLException {
        List<Student> students = service.getAllStudents();
        view.clearTable();
        for (Student s : students) {
            view.addTableData(new Object[]{s.getId(), s.getName(), s.getAge(), s.getEmail()});
        }
    }

    private Student getStudentFromFields() {
        try {
            int id = Integer.parseInt(view.getIdText());
            String name = view.getNameText();
            int age = Integer.parseInt(view.getAgeText());
            String email = view.getEmailText();
            return new Student(id, name, age, email);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("ID and Age must be numeric");
        }
    }
}
