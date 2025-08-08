package com.fortune.assignmentcsc514.ui.admin;

import com.fortune.assignmentcsc514.Router;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class AdminDashboardController {

    @FXML
    private void handleAddCashier(ActionEvent event) {
        Router.goToAddCashier();
    }

    @FXML
    private void handleViewTransactions(ActionEvent event) {
        Router.goToViewTransactions();
    }

    @FXML
    private void handleViewCashierDetails(ActionEvent event) {
        Router.goToCashierDetails();
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        Router.goToAdminLogin();
    }
}
