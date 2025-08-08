
package com.fortune.assignmentcsc514.ui.cashier;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;

public class Transaction {

    private final StringProperty date;
    private final StringProperty accountNumber;
    private final StringProperty type;
    private final StringProperty amount;
    private final StringProperty status;

    public Transaction(String date, String accountNumber, String type, String amount, String status) {
        this.date = new SimpleStringProperty(date);
        this.accountNumber = new SimpleStringProperty(accountNumber);
        this.type = new SimpleStringProperty(type);
        this.amount = new SimpleStringProperty(amount);
        this.status = new SimpleStringProperty(status);
    }

    public ObservableValue<String> dateProperty() {
        return date;
    }

    public ObservableValue<String> accountNumberProperty() {
        return accountNumber;
    }

    public ObservableValue<String> typeProperty() {
        return type;
    }

    public ObservableValue<String> amountProperty() {
        return amount;
    }

    public ObservableValue<String> statusProperty() {
        return status;
    }
}
