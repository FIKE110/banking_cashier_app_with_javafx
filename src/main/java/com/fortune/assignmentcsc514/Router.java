package com.fortune.assignmentcsc514;

import javafx.fxml.FXMLLoader;
import javafx.scene.layout.StackPane;
import javafx.scene.Parent;

import java.io.IOException;
import java.util.Objects;

public class Router {

    private static Router instance;
    private StackPane rootLayout;

    public Router(StackPane rootLayout) {
        this.rootLayout = rootLayout;
        instance = this;
    }

    public static Router getInstance() {
        return instance;
    }

    public void navigateTo(String fxmlFileName) {
        try {
            Parent page = FXMLLoader.load(Objects.requireNonNull(HelloApplication.class.getResource(fxmlFileName)));
            rootLayout.getChildren().setAll(page);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void goToCashierDetails() {
        getInstance().navigateTo("cashier-details-view.fxml");
    }

    public static void goToAdminDashboard() {
        getInstance().navigateTo("admin-dashboard-view.fxml");
    }

    public static void goToAddCashier() {
        getInstance().navigateTo("add-cashier-view.fxml");
    }

    public static void goToViewTransactions() {
        getInstance().navigateTo("transaction-view.fxml");
    }

    public static void goToAdminLogin() {
        getInstance().navigateTo("admin-login-view.fxml");
    }

    public static void goToCashierDashboard() {
        getInstance().navigateTo("cashier-dashboard-view.fxml");
    }

    public static void goToCashierLogin() {
        getInstance().navigateTo("cashier-login-view.fxml");
    }
}