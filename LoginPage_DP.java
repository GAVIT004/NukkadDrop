package com.prabhat.view;

import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import com.prabhat.controller.APIController;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class LoginPage_DP {

    public static Firestore logindb = FirestoreClient.getFirestore();

    public BorderPane createScene(Stage primaryStage) {
        primaryStage.setTitle("Login - Nukkad Drop");

        BorderPane root = new BorderPane();

        // Background image setup with null-check and fallback
        URL imageUrl = getClass().getResource("/Assets/image/back1.jpg");
        if (imageUrl == null) {
            System.out.println("Background image not found!");
        } else {
            BackgroundImage backgroundImage = new BackgroundImage(
                    new Image(imageUrl.toExternalForm(), 1550, 850, false, true),
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.DEFAULT,
                    BackgroundSize.DEFAULT
            );
            root.setBackground(new Background(backgroundImage));
        }

        // Centered form
        VBox formBox = new VBox(20);
        formBox.setAlignment(Pos.CENTER);
        formBox.setMaxWidth(400);
        formBox.setPadding(new Insets(40));
        formBox.setStyle("-fx-background-color: rgba(255,255,255,0.85); -fx-background-radius: 20; -fx-effect: dropshadow(three-pass-box, #aaa, 10, 0.5, 0, 0);");

        // Logo
        ImageView logoView = new ImageView(new Image("file:logo.png"));
        logoView.setFitHeight(80);
        logoView.setPreserveRatio(true);

        // Title
        Text title = new Text("🚚 Nukkad Drop Login");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 26));
        title.setFill(Color.web("#198754"));

        // Input fields
        TextField usernameField = createField("Enter Username or Email");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter Password");
        styleField(passwordField);

        TextField mobileField = createField("Enter Mobile Number");

        // Login button
        Button loginButton = new Button("Login");
        loginButton.setPrefHeight(45);
        loginButton.setDisable(true);
        styleLoginButton(loginButton, false);

        // Validation
        Runnable validate = () -> {
            boolean allFilled = !usernameField.getText().trim().isEmpty()
                    && !passwordField.getText().trim().isEmpty()
                    && !mobileField.getText().trim().isEmpty();

            setFieldBorder(usernameField);
            setFieldBorder(passwordField);
            setFieldBorder(mobileField);

            loginButton.setDisable(!allFilled);
            styleLoginButton(loginButton, allFilled);
        };

        usernameField.textProperty().addListener((obs, oldVal, newVal) -> validate.run());
        passwordField.textProperty().addListener((obs, oldVal, newVal) -> validate.run());
        mobileField.textProperty().addListener((obs, oldVal, newVal) -> validate.run());

        // Login action
        loginButton.setOnAction(e -> {
            String email = usernameField.getText().trim();
            String pass = passwordField.getText().trim();
            String mobile = mobileField.getText().trim();

            boolean success = APIController.signUpWithEmailAndPassword(email, pass);

            if (success) {
                Map<String, Object> loginData = new HashMap<>();
                loginData.put("email", email);
                loginData.put("password", pass);  // In production, hash the password!
                loginData.put("mobile", mobile);

                logindb.collection("logins").document(email).set(loginData);

                try {
                    new IntroPage_DP().start(new Stage());
                    ((Stage) loginButton.getScene().getWindow()).close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Login Failed");
                alert.setHeaderText(null);
                alert.setContentText("Invalid email or password. Please try again.");
                alert.showAndWait();
            }
        });

        formBox.getChildren().addAll(logoView, title, usernameField, passwordField, mobileField, loginButton);

        for (javafx.scene.Node node : formBox.getChildren()) {
            if (node instanceof TextField || node instanceof PasswordField || node instanceof Button) {
                ((Region) node).setMaxWidth(Double.MAX_VALUE);
            }
        }

        root.setCenter(formBox);
        return root;
    }

    private TextField createField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        styleField(field);
        return field;
    }

    private void styleField(TextField field) {
        field.setPrefHeight(45);
        field.setStyle("-fx-font-size: 14px; -fx-background-radius: 10; -fx-padding: 10 14;");
    }

    private void setFieldBorder(TextField field) {
        if (field.getText().trim().isEmpty()) {
            field.setStyle("-fx-border-color: red; -fx-border-width: 2px; -fx-border-radius: 10;"
                    + "-fx-effect: dropshadow(gaussian, red, 5, 0.5, 0, 0);"
                    + "-fx-font-size: 14px; -fx-background-radius: 10; -fx-padding: 10 14;");
        } else {
            styleField(field);
        }
    }

    private void styleLoginButton(Button button, boolean enabled) {
        if (enabled) {
            button.setStyle("-fx-background-color: linear-gradient(to right, #2c7be5, #1a66cc);"
                    + "-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;"
                    + "-fx-background-radius: 20; -fx-border-radius: 20;");
        } else {
            button.setStyle("-fx-background-color: #bbbbbb;"
                    + "-fx-text-fill: white; -fx-font-size: 16px; -fx-background-radius: 20;");
        }
    }
}
