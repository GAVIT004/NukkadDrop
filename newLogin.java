package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class newLogin {

    public Parent createScene(Stage mainStage) {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(30));

        VBox centerBox = new VBox(15);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(20));
        centerBox.setStyle("-fx-background-color: rgba(255, 255, 255, 0.8);"
                + "-fx-background-radius: 10; -fx-border-color: #ccc; -fx-border-radius: 10;");

        Label title = new Label("Login");
        title.setFont(new Font("Arial", 28));
        title.setTextFill(Color.DARKBLUE);

        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter username");
        usernameField.setMaxWidth(250);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");
        passwordField.setMaxWidth(250);

        Label resultLabel = new Label();
        resultLabel.setTextFill(Color.RED);

        Button loginBtn = new Button("Login");
        loginBtn.setPrefWidth(150);
        loginBtn.setStyle("-fx-background-color: #3b8beb; -fx-text-fill: white;");

        loginBtn.setOnAction(e -> {
            String user = usernameField.getText();
            String pass = passwordField.getText();

            if (user.isEmpty() || pass.isEmpty()) {
                resultLabel.setText("Please enter username and password.");
            } else {
                // TODO: Add your login verification logic here (e.g., Firestore auth)
                resultLabel.setText("Attempting to login...");
            }
        });

        centerBox.getChildren().addAll(title, usernameField, passwordField, loginBtn, resultLabel);
        root.setCenter(centerBox);

        // // Back Button
        // Button backButton = new Button("← Back");
        // backButton.setStyle("-fx-background-color: transparent; -fx-text-fill: blue; -fx-underline: true;");
        // backButton.setOnAction(e -> {
        //     bpRegistration bpPage = new bpRegistration();
        //     Scene backScene = new Scene(bpPage.createScene(mainStage), 800, 600);
        //     mainStage.setScene(backScene);
        // });

        // HBox topBar = new HBox(backButton);
        // topBar.setAlignment(Pos.TOP_LEFT);
        // topBar.setPadding(new Insets(10));
        // root.setTop(topBar);

        return root;
    }
}
