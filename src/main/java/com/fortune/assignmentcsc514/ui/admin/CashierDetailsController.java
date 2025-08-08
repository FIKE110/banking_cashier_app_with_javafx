package com.fortune.assignmentcsc514.ui.admin;

import com.fortune.assignmentcsc514.Router;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;

public class CashierDetailsController {

    @FXML
    private TextField searchField;

    @FXML
    private TableView<CashierLog> cashierTableView;

    @FXML
    private TableColumn<CashierLog, String> cashierIdColumn;

    @FXML
    private TableColumn<CashierLog, LocalTime> loginTimeColumn;

    @FXML
    private TableColumn<CashierLog, LocalTime> logoutTimeColumn;

    @FXML
    private TableColumn<CashierLog, Double> amountColumn;

    @FXML
    private TableColumn<CashierLog, LocalDate> dateColumn;

    private final ObservableList<CashierLog> cashierLogs = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        cashierIdColumn.setCellValueFactory(new PropertyValueFactory<>("cashierId"));
        loginTimeColumn.setCellValueFactory(new PropertyValueFactory<>("loginTime"));
        logoutTimeColumn.setCellValueFactory(new PropertyValueFactory<>("logoutTime"));
        amountColumn.setCellValueFactory(new PropertyValueFactory<>("amount"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));

        // Load mock data
        cashierLogs.addAll(
                new CashierLog("C001", LocalTime.of(9, 0), LocalTime.of(17, 0), 2500.00, LocalDate.now()),
                new CashierLog("C002", LocalTime.of(10, 30), LocalTime.of(18, 30), 3200.50, LocalDate.now()),
                new CashierLog("C003", LocalTime.of(8, 45), LocalTime.of(16, 45), 1800.75, LocalDate.now()),
                 new CashierLog("C004", LocalTime.of(11, 0), LocalTime.of(19, 0), 4100.00, LocalDate.now().minusDays(1)),
                new CashierLog("C005", LocalTime.of(9, 15), LocalTime.of(17, 15), 2800.25, LocalDate.now().minusDays(1))
        );

        cashierTableView.setItems(cashierLogs);
    }

    @FXML
    void handleSearch(ActionEvent event) {
        String searchQuery = searchField.getText().toLowerCase();
        if (searchQuery.isEmpty()) {
            cashierTableView.setItems(cashierLogs);
            return;
        }
        ObservableList<CashierLog> filteredList = cashierLogs.filtered(log ->
                log.getCashierId().toLowerCase().contains(searchQuery)
        );
        cashierTableView.setItems(filteredList);
    }

    @FXML
    void goBack(ActionEvent event) throws IOException {
        Router.goToAdminDashboard();
    }
}
