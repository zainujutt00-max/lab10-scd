package com.mycompany.sms;

import com.mycompany.sms.controller.StudentController;
import com.mycompany.sms.repository.StudentRepository;
import com.mycompany.sms.service.StudentService;
import com.mycompany.sms.view.StudentView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StudentRepository repository = new StudentRepository();
            StudentService service = new StudentService(repository);
            StudentView view = new StudentView();
            new StudentController(view, service);
            view.setVisible(true);
        });
    }
}
