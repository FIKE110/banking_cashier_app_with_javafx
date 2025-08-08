package com.fortune.assignmentcsc514.ui.cashier;

import com.fortune.assignmentcsc514.HelloApplication;
import com.fortune.assignmentcsc514.Router;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TransactionController {

    @FXML
    private TextField accountNumberField;

    @FXML
    private TextField amountField;

    @FXML
    private ChoiceBox<String> transactionTypeChoiceBox;

    @FXML
    private TextField toAccountNumberField;

    @FXML
    private TableView<Transaction> transactionTable;
    @FXML
    private TableColumn<Transaction, String> dateColumn;
    @FXML
    private TableColumn<Transaction, String> accountNumberColumn;
    @FXML
    private TableColumn<Transaction, String> typeColumn;
    @FXML
    private TableColumn<Transaction, String> amountColumn;
    @FXML
    private TableColumn<Transaction, String> statusColumn;

    private ObservableList<Transaction> transactionData;

    @FXML
    public void initialize() {
        transactionData = FXCollections.observableArrayList();

        dateColumn.setCellValueFactory(data -> data.getValue().dateProperty());
        accountNumberColumn.setCellValueFactory(data -> data.getValue().accountNumberProperty());
        typeColumn.setCellValueFactory(data -> data.getValue().typeProperty());
        amountColumn.setCellValueFactory(data -> data.getValue().amountProperty());
        statusColumn.setCellValueFactory(data -> data.getValue().statusProperty());

        transactionTable.setItems(transactionData);

        transactionData.add(new Transaction(now(), "1234567890", "Deposit", "₦500.00", "Completed"));
        transactionData.add(new Transaction(now(), "9876543210", "Withdraw", "₦200.00", "Completed"));
        transactionData.add(new Transaction(now(), "1234567890", "Deposit", "₦1500.00", "Completed"));
        transactionData.add(new Transaction(now(), "9876543210", "Withdraw", "₦750.00", "Completed"));
        transactionData.add(new Transaction(now(), "1122334455", "Deposit", "₦2500.00", "Completed"));
        transactionData.add(new Transaction(now(), "5566778899", "Withdraw", "₦1200.00", "Completed"));
        transactionData.add(new Transaction(now(), "1234567890", "Transfer", "₦300.00", "Completed"));
        transactionData.add(new Transaction(now(), "9876543210", "Deposit", "₦5000.00", "Completed"));
        transactionData.add(new Transaction(now(), "1122334455", "Withdraw", "₦1800.00", "Completed"));
        transactionData.add(new Transaction(now(), "5566778899", "Deposit", "₦3200.00", "Completed"));
        transactionData.add(new Transaction(now(), "1234567890", "Withdraw", "₦400.00", "Completed"));
        transactionData.add(new Transaction(now(), "9876543210", "Transfer", "₦600.00", "Completed"));
        transactionData.add(new Transaction(now(), "1122334455", "Deposit", "₦2100.00", "Completed"));
        transactionData.add(new Transaction(now(), "5566778899", "Withdraw", "₦900.00", "Completed"));
        transactionData.add(new Transaction(now(), "1234567890", "Deposit", "₦4500.00", "Completed"));
        transactionData.add(new Transaction(now(), "9876543210", "Withdraw", "₦1100.00", "Completed"));
        transactionData.add(new Transaction(now(), "1122334455", "Transfer", "₦850.00", "Completed"));
        transactionData.add(new Transaction(now(), "5566778899", "Deposit", "₦6000.00", "Completed"));
        transactionData.add(new Transaction(now(), "1234567890", "Withdraw", "₦250.00", "Completed"));
        transactionData.add(new Transaction(now(), "9876543210", "Deposit", "₦10000.00", "Completed"));
    }

    @FXML
    private void handleSubmitTransaction() {
        String accountNumber = accountNumberField.getText();
        String amount = amountField.getText();
        String type = transactionTypeChoiceBox.getValue();
        String toAccount = toAccountNumberField.getText();

        if (accountNumber.isEmpty() || amount.isEmpty() || type == null) {
            showAlert("Missing Information", "Please fill in all required fields.");
            return;
        }

        if (type.equals("Transfer") && toAccount.isEmpty()) {
            showAlert("Missing To Account", "Please enter recipient account number for transfer.");
            return;
        }

        transactionData.add(new Transaction(now(), accountNumber, type, "$" + amount, "Completed"));

        clearForm();
    }

    @FXML
    private void handleClearForm() {
        clearForm();
    }

    private void clearForm() {
        accountNumberField.clear();
        amountField.clear();
        transactionTypeChoiceBox.setValue(null);
        toAccountNumberField.clear();
    }

    private String now() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    @FXML
    private void handleBack() {
        Router.goToCashierDashboard();
    }
}
