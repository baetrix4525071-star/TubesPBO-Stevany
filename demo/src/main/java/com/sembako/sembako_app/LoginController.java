package com.sembako.sembako_app;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;

public class LoginController {

    private static String currentUsername = "Pengguna";
    private static String currentRole = "PELANGGAN";

    public static String getCurrentUsername() {
        return currentUsername;
    }

    public static String getCurrentRole() {
        return currentRole;
    }

    public static Scene createLoginScene(final Stage stage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #111111;");

        HBox topBar = new HBox(12);
        topBar.setPadding(new Insets(16, 28, 16, 28));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle(
                "-fx-background-color: #0d0d0d; " +
                "-fx-border-color: #242424; " +
                "-fx-border-width: 0 0 1 0;"
        );

        Label lblBrand = new Label("TOKO SEMBAKO BERKAH");
        lblBrand.setStyle(
                "-fx-text-fill: #ffffff; " +
                "-fx-font-size: 15px; " +
                "-fx-font-weight: bold;"
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label lblTag = new Label("MONOCHROME EDITION");
        lblTag.setStyle(
                "-fx-text-fill: #b3b3b3; " +
                "-fx-font-size: 11px; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 5 10; " +
                "-fx-background-color: #1a1a1a; " +
                "-fx-border-color: #2f2f2f; " +
                "-fx-border-radius: 4; " +
                "-fx-background-radius: 4;"
        );

        topBar.getChildren().addAll(lblBrand, spacer, lblTag);
        root.setTop(topBar);

        VBox card = new VBox(12);
        card.setMaxWidth(420);
        card.setPadding(new Insets(28, 30, 28, 30));
        card.setStyle(
                "-fx-background-color: #ffffff; " +
                "-fx-background-radius: 10; " +
                "-fx-border-color: #dedede; " +
                "-fx-border-radius: 10;"
        );

        Label lblTitle = new Label("MASUK AKUN");
        lblTitle.setStyle(
                "-fx-font-size: 22px; " +
                "-fx-font-weight: bold; " +
                "-fx-text-fill: #111111;"
        );

        Label lblDesc = new Label("Pilih peran ADMIN atau PELANGGAN lalu klik Masuk Aplikasi.");
        lblDesc.setStyle("-fx-font-size: 12px; -fx-text-fill: #666666;");
        lblDesc.setWrapText(true);

        Label lblUser = new Label("Username");
        lblUser.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #222222;");

        final TextField txtUsername = new TextField();
        txtUsername.setPromptText("Contoh: admin atau pelanggan1");
        txtUsername.setPrefHeight(38);
        txtUsername.setStyle(
                "-fx-background-color: #fafafa; " +
                "-fx-text-fill: #111111; " +
                "-fx-border-color: #cccccc; " +
                "-fx-border-radius: 5; " +
                "-fx-background-radius: 5; " +
                "-fx-padding: 0 10;"
        );

        Label lblPass = new Label("Password");
        lblPass.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #222222;");

        final PasswordField txtPassword = new PasswordField();
        txtPassword.setPromptText("Masukkan password");
        txtPassword.setPrefHeight(38);
        txtPassword.setStyle(
                "-fx-background-color: #fafafa; " +
                "-fx-text-fill: #111111; " +
                "-fx-border-color: #cccccc; " +
                "-fx-border-radius: 5; " +
                "-fx-background-radius: 5; " +
                "-fx-padding: 0 10;"
        );

        Label lblRole = new Label("Masuk Sebagai");
        lblRole.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #222222;");

        final ComboBox<String> cbRole = new ComboBox<String>();
        cbRole.getItems().addAll("PELANGGAN", "ADMIN");
        cbRole.setValue("PELANGGAN");
        cbRole.setMaxWidth(Double.MAX_VALUE);
        cbRole.setPrefHeight(38);
        cbRole.setStyle(
                "-fx-background-color: #fafafa; " +
                "-fx-border-color: #cccccc; " +
                "-fx-border-radius: 5; " +
                "-fx-background-radius: 5;"
        );

        Button btnMasuk = new Button("Masuk Aplikasi");
        btnMasuk.setMaxWidth(Double.MAX_VALUE);
        btnMasuk.setPrefHeight(42);
        btnMasuk.setStyle(
                "-fx-background-color: #111111; " +
                "-fx-text-fill: #ffffff; " +
                "-fx-font-size: 13px; " +
                "-fx-font-weight: bold; " +
                "-fx-background-radius: 5; " +
                "-fx-cursor: hand;"
        );

        btnMasuk.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                String user = txtUsername.getText().trim();
                if (user.isEmpty()) {
                    user = "Pengguna";
                }
                String role = cbRole.getValue() == null ? "PELANGGAN" : cbRole.getValue().trim().toUpperCase();

                currentUsername = user;
                currentRole = role;

                try {
                    stage.setScene(DashboardController.createDashboardScene(stage, user, role));
                } catch (Exception ex) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Gagal Membuka Dashboard");
                    alert.setHeaderText("Terjadi kesalahan saat membuka halaman utama");
                    alert.setContentText(ex.getMessage());
                    alert.showAndWait();
                }
            }
        });

        card.getChildren().addAll(
                lblTitle,
                lblDesc,
                lblUser,
                txtUsername,
                lblPass,
                txtPassword,
                lblRole,
                cbRole,
                btnMasuk
        );

        VBox centerBox = new VBox(card);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(24));
        root.setCenter(centerBox);

        Scene scene = new Scene(root, 1140, 720);
        URL cssUrl = LoginController.class.getResource("/shopee-sembako.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }
        return scene;
    }
}