package com.prabhat.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.prabhat.dao.delivarydao;

public class RegisterPage_DP {

    private final delivarydao delDao = new delivarydao();
    private File licenseFile = null;
    private final List<File> vehicleImages = new ArrayList<>();
    private static final String BUCKET = "superx-8132e.firebasestorage.app";
    private Stage primaryStage;
    private Scene scene;
    private String LicenseUrl;
    private String VehicleImgUrl;
    private Runnable onBackHandler;
    private Button registerButton; // Added class-level reference

    public void setStage(Stage stage) {
        this.primaryStage = stage;
    }

    public void setScene(Scene scene) {
        this.scene = scene;
    }

    public BorderPane createScene(Runnable onback) {
        this.onBackHandler = onback;
        primaryStage.setTitle("Register - Nukkad Drop");

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #e6fff3, #cde6ff);");

        VBox formBox = new VBox(15);
        formBox.setAlignment(Pos.CENTER);
        formBox.setMaxWidth(500);
        formBox.setPadding(new Insets(40));

        // Back button at top left
        HBox topBar = new HBox();
        topBar.setAlignment(Pos.BOTTOM_CENTER);
        Button backButton = new Button("← Back");
        backButton.setStyle("-fx-background-color: transparent; -fx-text-fill: #198754; -fx-font-weight: bold;");
        backButton.setOnAction(e -> onBackHandler.run());
        topBar.getChildren().add(backButton);

        ImageView logoView = new ImageView(new Image("file:logo.png"));
        logoView.setFitHeight(80);
        logoView.setPreserveRatio(true);

        Text title = new Text("🚚 Register for Nukkad Drop");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 26));
        title.setFill(Color.web("#198754"));

        TextField usernameField = createField("Enter Username");
        TextField emailField = createField("Enter Email");
        TextField mobileField = createField("Enter Mobile Number");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter Password");
        passwordField.setPrefHeight(45);
        passwordField.setStyle("-fx-font-size: 14px; -fx-background-radius: 10;");

        Label licenseLabel = new Label("No licence uploaded");
        Button uploadLicenseButton = new Button("📄 Upload Licence");
        styleUploadButton(uploadLicenseButton);
        uploadLicenseButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Upload License (PDF/Image)");
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("PDF/Image", "*.pdf", "*.png", "*.jpg", "*.jpeg"));
            File file = fileChooser.showOpenDialog(primaryStage);
            if (file != null) {
                licenseFile = file;
                LicenseUrl = uploadToFirebase(file, "licenses/" + file.getName());
                if (LicenseUrl != null) {
                    licenseLabel.setText("Uploaded: " + file.getName());
                } else {
                    licenseLabel.setText("Upload failed.");
                }
            }
            validateFields(usernameField, emailField, mobileField, passwordField);
        });

        Label vehicleImagesLabel = new Label("No vehicle images uploaded");
        Button uploadVehicleImagesButton = new Button("🚗 Upload Vehicle Images (Min 4)");
        styleUploadButton(uploadVehicleImagesButton);
        uploadVehicleImagesButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Upload Vehicle Images");
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg"));

            List<File> files = fileChooser.showOpenMultipleDialog(primaryStage);
            if (files != null && files.size() >= 4) {
                vehicleImages.clear();
                StringBuilder status = new StringBuilder("Uploaded: ");
                for (File f : files) {
                    vehicleImages.add(f);
                    VehicleImgUrl = uploadToFirebase(f, "vehicles/" + f.getName());
                    if (VehicleImgUrl != null) {
                        status.append(f.getName()).append(", ");
                    }
                }
                vehicleImagesLabel.setText(status.toString().replaceAll(", $", ""));
            } else {
                vehicleImagesLabel.setText("Select at least 4 images.");
            }
            validateFields(usernameField, emailField, mobileField, passwordField);
        });

        // Create register button and keep reference
        registerButton = new Button("Register");
        registerButton.setPrefHeight(45);
        registerButton.setMaxWidth(Double.MAX_VALUE);
        styleRegisterButton(registerButton, false);
        registerButton.setDisable(true);

        // Button container for alignment
        HBox buttonBox = new HBox(20);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(registerButton);

        formBox.getChildren().addAll(
                logoView, title, usernameField, emailField, mobileField, passwordField,
                uploadLicenseButton, licenseLabel, uploadVehicleImagesButton, vehicleImagesLabel, buttonBox, topBar);

        Runnable validateAction = () -> validateFields(usernameField, emailField, mobileField, passwordField);
        usernameField.textProperty().addListener((obs, oldVal, newVal) -> validateAction.run());
        emailField.textProperty().addListener((obs, oldVal, newVal) -> validateAction.run());
        mobileField.textProperty().addListener((obs, oldVal, newVal) -> validateAction.run());
        passwordField.textProperty().addListener((obs, oldVal, newVal) -> validateAction.run());

        registerButton.setOnAction(e -> {
            if (!registerButton.isDisabled()) {
                Map<String, Object> delMap = new HashMap<>();
                delMap.put("username", usernameField.getText());
                delMap.put("email", emailField.getText());
                delMap.put("contact", mobileField.getText());
                delMap.put("vehicleImgUrl", VehicleImgUrl);
                delMap.put("licenseImgUrl", LicenseUrl);
                delMap.put("isVerified", false);

                try {
                    delDao.addData("Delivery Partner", emailField.getText() + "_DeliveryPartner", delMap);
                } catch (Exception exp) {
                    exp.printStackTrace();
                }

                // Show confirmation and navigate back
                showSuccessAlert();
                onBackHandler.run();
            }
        });

        root.setCenter(formBox);
        return root;
    }

    private void showSuccessAlert() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Registration Successful");
        alert.setHeaderText(null);
        alert.setContentText("Your delivery partner registration was successful!");
        alert.showAndWait();
    }

    private TextField createField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setPrefHeight(45);
        field.setStyle("-fx-font-size: 14px; -fx-background-radius: 10;");
        return field;
    }

    private void styleUploadButton(Button button) {
        button.setStyle(
                "-fx-background-color: #6f42c1; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 15; -fx-padding: 10 20;");
    }

    private void validateFields(TextField username, TextField email, TextField mobile, PasswordField password) {
        boolean allFilled = !username.getText().trim().isEmpty()
                && !email.getText().trim().isEmpty()
                && !mobile.getText().trim().isEmpty()
                && !password.getText().trim().isEmpty()
                && licenseFile != null
                && vehicleImages.size() >= 4;

        // Use the class-level reference instead of searching the layout
        registerButton.setDisable(!allFilled);
        styleRegisterButton(registerButton, allFilled);
    }

    private void styleRegisterButton(Button button, boolean enabled) {
        if (enabled) {
            button.setStyle(
                    "-fx-background-color: linear-gradient(to right, #2c7be5, #1a66cc);" +
                            "-fx-text-fill: white;" +
                            "-fx-font-size: 16px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-background-radius: 20;" +
                            "-fx-border-radius: 20;");
        } else {
            button.setStyle(
                    "-fx-background-color: #bbbbbb;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-size: 16px;" +
                            "-fx-background-radius: 20;");
        }
    }

    private String uploadToFirebase(File file, String storagePath) {
        try {
            String encodedPath = URLEncoder.encode(storagePath, "UTF-8").replace("+", "%20");
            String urlStr = "https://firebasestorage.googleapis.com/v0/b/" + BUCKET + "/o?uploadType=media&name="
                    + encodedPath;

            HttpURLConnection conn = (HttpURLConnection) new URL(urlStr).openConnection();
            conn.setDoOutput(true);
            conn.setRequestMethod("POST");

            String mimeType = Files.probeContentType(file.toPath());
            if (mimeType == null)
                mimeType = "application/octet-stream";
            conn.setRequestProperty("Content-Type", mimeType);

            try (OutputStream os = conn.getOutputStream(); FileInputStream fis = new FileInputStream(file)) {
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = fis.read(buffer)) != -1) {
                    os.write(buffer, 0, bytesRead);
                }
            }

            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                return "https://firebasestorage.googleapis.com/v0/b/" + BUCKET + "/o/" +
                        encodedPath + "?alt=media";
            } else {
                System.out.println("Upload failed: " + responseCode);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}