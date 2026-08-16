package com.prabhat.view;

import com.prabhat.dao.shopdao;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import java.util.Map;

public class ProfilePageWithBack extends Application {

    private VBox fieldsContainer = new VBox(15); // Container for dynamic fields

    @Override
    public void start(Stage primaryStage) {
        Scene scene = new Scene(createProfileContent(primaryStage), 1200, 750);
        primaryStage.setTitle("Shopkeeper Profile - NukkadDrop");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Parent createProfileContent(Stage primaryStage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #0D47A1;");

        // Profile Card
        VBox card = new VBox(20);
        card.setPadding(new Insets(30));
        card.setAlignment(Pos.TOP_CENTER);
        card.setMaxWidth(450);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 20px; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0.3, 0, 3);");

        // UI Header
        ImageView profileImage = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/869/869636.png")); 
        profileImage.setFitHeight(100);
        profileImage.setFitWidth(100);

        Label titleLabel = new Label("Shop Profile");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        titleLabel.setTextFill(Color.web("#1976D2"));

        // Placeholder during loading
        fieldsContainer.setAlignment(Pos.CENTER_LEFT);
        fieldsContainer.getChildren().add(new Label("🔄 Fetching live data..."));

        // 🔥 Trigger Data Fetch using welcomePage.userEmail
        loadShopkeeperData(welcomePage.userEmail);

        // Back Button
        Button backButton = new Button("← Back");
        backButton.setPadding(new Insets(10, 30, 10, 30));
        backButton.setStyle("-fx-background-color: #E0E0E0; -fx-text-fill: #0D47A1; -fx-font-weight: bold; -fx-background-radius: 20px; -fx-cursor: hand;");
        backButton.setOnAction(e -> {
            try {
                new homepage().start(primaryStage);
            } catch(Exception ex) {
                ex.printStackTrace();
            }
        });

        card.getChildren().addAll(profileImage, titleLabel, fieldsContainer, backButton);
        StackPane centerPane = new StackPane(card);
        root.setCenter(centerPane);

        return root;
    }

    private void loadShopkeeperData(String email) {
        if (email == null || email.isEmpty()) {
            Platform.runLater(() -> fieldsContainer.getChildren().setAll(new Label("❌ Error: Session not found.")));
            return;
        }

        new Thread(() -> {
            try {
                shopdao dao = new shopdao();
                Map<String, Object> data = dao.getShopData(email); // Fetches live Map from Firestore

                Platform.runLater(() -> {
                    fieldsContainer.getChildren().clear(); // REMOVE "FETCHING DATA" LABEL
                    
                    if (data != null) {
                        // Matching your Firestore screenshot keys exactly
                        String shopName = String.valueOf(data.getOrDefault("shopName", "N/A"));
                        String ownerName = String.valueOf(data.getOrDefault("ownerName", "N/A"));
                        String address = String.valueOf(data.getOrDefault("address", "N/A"));
                        String contact = String.valueOf(data.getOrDefault("contact", "N/A"));

                        // Build UI with fresh data
                        fieldsContainer.getChildren().addAll(
                            createField("🏪 Shop Name:", shopName),
                            createField("👤 Owner:", ownerName),
                            createField("✉️ Email:", email),
                            createField("📍 Address:", address),
                            createField("📞 Contact:", contact)
                        );
                    } else {
                        fieldsContainer.getChildren().add(new Label("❌ No profile document found in Firestore."));
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                Platform.runLater(() -> fieldsContainer.getChildren().setAll(new Label("⚠️ Database Error.")));
            }
        }).start();
    }

    private VBox createField(String labelText, String valueText) {
        Label label = new Label(labelText);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        label.setTextFill(Color.web("#0D47A1"));

        Label value = new Label(valueText);
        value.setFont(Font.font("Arial", 16));
        value.setTextFill(Color.web("#424242"));
        value.setWrapText(true);

        return new VBox(2, label, value);
    }
}