package com.fortune.assignmentcsc514.ui.cashier;

import com.fortune.assignmentcsc514.Router;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class CashierDashboardController {

    @FXML
    private void handleNewTransaction(ActionEvent event) {
        Router.goToViewTransactions();
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        Router.goToAdminLogin();
    }
}
