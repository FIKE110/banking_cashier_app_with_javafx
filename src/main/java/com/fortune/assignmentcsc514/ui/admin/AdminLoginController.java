package com.fortune.assignmentcsc514.ui.admin;

import com.fortune.assignmentcsc514.Router;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class AdminLoginController {

    @FXML
    private TextField adminIdField;

    @FXML
    private PasswordField adminPasswordField;

    @FXML
    private void handleLogin(ActionEvent event) {
        // Add login logic here
        // For now, just navigate to admin dashboard
        Router.goToAdminDashboard();
    }
}
