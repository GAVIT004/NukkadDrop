package com.prabhat.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class ProfilePageWithBack extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Root layout with dark blue background
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #0D47A1;");

        // ===== Profile Card =====
        VBox card = new VBox(20);
        card.setPadding(new Insets(30));
        card.setAlignment(Pos.TOP_CENTER);
        card.setMaxWidth(350);
        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 20px;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0.3, 0, 3);"
        );

        // Profile photo
        ImageView profileImage = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/3135/3135715.png"));
        profileImage.setFitHeight(100);
        profileImage.setFitWidth(100);
        profileImage.setPreserveRatio(true);

        // Profile title
        Label title = new Label("My Profile");
        title.setFont(Font.font("Arial", 32));
        title.setTextFill(Color.web("#1976D2"));

        // ===== Profile Info =====
        VBox fieldsBox = new VBox(15);
        fieldsBox.setAlignment(Pos.CENTER_LEFT);

        fieldsBox.getChildren().addAll(
            createField("👤 Name:", "Vivek Desale"),
            createField("🏠 Address:", "123, Sai Nagar, Nashik"),
            createField("📞 Phone No:", "+91-9876543210")
        );

        // ===== Back Button =====
        Button backButton = new Button("← Back");
        backButton.setStyle("-fx-background-color: #E0E0E0; -fx-text-fill: #0D47A1; -fx-font-weight: bold; -fx-background-radius: 20px;");
        backButton.setOnAction(e -> {
            System.out.println("Back clicked!");
            // Add navigation logic here
        });

        VBox.setMargin(backButton, new Insets(20, 0, 0, 0));

        // Add components to card
        card.getChildren().addAll(profileImage, title, fieldsBox, backButton);

        // Center card in the scene using StackPane
        StackPane centerPane = new StackPane(card);
        centerPane.setAlignment(Pos.CENTER);
        centerPane.setPadding(new Insets(50));
        root.setCenter(centerPane);

        Scene scene = new Scene(root, 1200, 750);
        primaryStage.setTitle("Profile - NukkadDrop");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox createField(String labelText, String valueText) {
        Label label = new Label(labelText);
        label.setFont(Font.font("Arial", 25));
        label.setTextFill(Color.web("#0D47A1"));

        Label value = new Label(valueText);
        value.setFont(Font.font("Arial", 20));
        value.setTextFill(Color.web("#424242"));

        VBox fieldBox = new VBox(4, label, value);
        return fieldBox;
    }

    
}
