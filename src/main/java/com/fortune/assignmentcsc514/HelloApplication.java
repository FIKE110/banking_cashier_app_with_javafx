package com.fortune.assignmentcsc514;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    private static Stage primaryStage;

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;
        StackPane rootLayout = new StackPane();
        Scene scene = new Scene(rootLayout, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Banking System");
        primaryStage.setFullScreen(true);
        primaryStage.show();

        new Router(rootLayout);
        Router.goToAdminLogin();
    }

    public static void main(String[] args) {
        launch();
    }
}