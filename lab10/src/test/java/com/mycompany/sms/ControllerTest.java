package com.mycompany.sms;

import com.mycompany.sms.controller.StudentController;
import com.mycompany.sms.model.Student;
import com.mycompany.sms.service.StudentService;
import com.mycompany.sms.view.StudentView;
import org.junit.jupiter.api.Test;

import java.awt.event.ActionEvent;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ControllerTest {

    @Test
    void testControllerInitialization() {
        StudentView view = new StudentView();
        StudentService service = new StudentService(null);
        StudentController controller = new StudentController(view, service);
        assertNotNull(controller);
        view.dispose(); // Cleanup
    }
}
