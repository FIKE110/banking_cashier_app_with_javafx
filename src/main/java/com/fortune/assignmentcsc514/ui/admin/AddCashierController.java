package com.fortune.assignmentcsc514.ui.admin;

import com.fortune.assignmentcsc514.Router;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class AddCashierController {

    @FXML
    private TextField cashierIdField;

    @FXML
    private TextField cashierNameField;

    @FXML
    private PasswordField cashierPasswordField;

    @FXML
    private void handleAddCashier(ActionEvent event) {
        // Add logic to save cashier details
        System.out.println("Cashier Added");
        Router.goToAdminDashboard();
    }

    @FXML
    private void handleBack(ActionEvent event) {
        Router.goToAdminDashboard();
    }
}
