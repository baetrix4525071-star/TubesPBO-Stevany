package com.sembako.sembako_app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // Memuat file FXML dengan jalur mutlak dari folder resources
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/sembako/sembako_app/login-view.fxml"));
            Parent root = loader.load();

            Scene scene = new Scene(root, 600, 400);

            primaryStage.setTitle("Aplikasi Penjualan Sembako - Login");
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}