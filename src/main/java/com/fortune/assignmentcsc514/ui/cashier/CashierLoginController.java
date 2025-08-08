package com.fortune.assignmentcsc514.ui.cashier;

import com.fortune.assignmentcsc514.Router;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class CashierLoginController {

    @FXML
    private TextField cashierIdField;

    @FXML
    private PasswordField cashierPasswordField;

    @FXML
    private void handleLogin(ActionEvent event) {
        // Add login logic here
        Router.goToCashierDashboard();
    }
}
