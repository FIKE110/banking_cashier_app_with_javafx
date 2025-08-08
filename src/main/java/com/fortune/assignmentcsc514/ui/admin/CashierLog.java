package com.fortune.assignmentcsc514.ui.admin;

import java.time.LocalDate;
import java.time.LocalTime;

public class CashierLog {
    private String cashierId;
    private LocalTime loginTime;
    private LocalTime logoutTime;
    private double amount;
    private LocalDate date;

    public CashierLog(String cashierId, LocalTime loginTime, LocalTime logoutTime, double amount, LocalDate date) {
        this.cashierId = cashierId;
        this.loginTime = loginTime;
        this.logoutTime = logoutTime;
        this.amount = amount;
        this.date = date;
    }

    public String getCashierId() {
        return cashierId;
    }

    public LocalTime getLoginTime() {
        return loginTime;
    }

    public LocalTime getLogoutTime() {
        return logoutTime;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }
}
