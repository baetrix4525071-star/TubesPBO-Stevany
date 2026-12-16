package com.sembako.sembako_app;

import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Aplikasi Penjualan Sembako Berkah - PBO");
        primaryStage.setScene(LoginController.createLoginScene(primaryStage));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}