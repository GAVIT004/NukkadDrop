package com.prabhat.view;

import com.prabhat.model.BusinessOwnerDataAd;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class BusinessOwnerDetailsPage {

    public static void show(Stage stage, BusinessOwnerDataAd owner) {
        // Check if valid owner data was passed
        if (owner == null) {
            showAlert("Error", "Business owner data not found.");
            BusinessOwnerPage.show(stage);
            return;
        }

        // Main title with enhanced styling
        Label title = new Label("Business Owner Details");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        title.setPadding(new Insets(0, 0, 20, 0));

        // User profile image
        ImageView userIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/149/149071.png"));
        userIcon.setFitWidth(80);
        userIcon.setFitHeight(80);

        // Create owner details fields
        TextField nameField = createReadOnlyField(owner.getOwnerName());
        TextField businessField = createReadOnlyField(owner.getBusinessName());
        TextField emailField = createReadOnlyField(owner.getEmail());
        TextField contactField = createReadOnlyField(owner.getContact());
        TextField addressField = createReadOnlyField(owner.getAddress() != null ? owner.getAddress() : "N/A");

        // Owner details card with improved styling
        VBox userInfoBox = new VBox(15,
                userIcon,
                labeledField("Name:", nameField),
                labeledField("Business Name:", businessField),
                labeledField("Email:", emailField),
                labeledField("Contact:", contactField),
                labeledField("Address:", addressField));
        userInfoBox.setPadding(new Insets(25));
        userInfoBox.setStyle("-fx-background-color: #E3F2FD; -fx-background-radius: 12; " +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.5, 0, 2);");
        userInfoBox.setPrefWidth(400);
        userInfoBox.setAlignment(Pos.TOP_CENTER);

        // Subscription section title
        Label subLabel = new Label("Subscription Info");
        subLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        subLabel.setPadding(new Insets(0, 0, 10, 0));

        // Subscription fields
        TextField currentPlanField = createReadOnlyField(owner.getPlan() != null ? owner.getPlan() : "3-Month");
        TextField startDateField = createReadOnlyField(owner.getSubscriptionStart() != null ? owner.getSubscriptionStart() : "25 May 2025");
        TextField statusField = createReadOnlyField(owner.getStatus() != null ? owner.getStatus() : "N/A");

        // Subscription card with improved styling
        VBox subscriptionBox = new VBox(15,
                subLabel,
                labeledField("Current Plan:", currentPlanField),
                labeledField("Start Date:", startDateField),
                labeledField("Status:", statusField));
        subscriptionBox.setPadding(new Insets(25));
        subscriptionBox.setStyle("-fx-background-color: #F1F8E9; -fx-background-radius: 12; " +
                               "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0.5, 0, 2);");
        subscriptionBox.setPrefWidth(400);

        // Centered card container
        HBox cardsHBox = new HBox(40, userInfoBox, subscriptionBox);
        cardsHBox.setAlignment(Pos.CENTER);
        StackPane cardsContainer = new StackPane(cardsHBox);
        cardsContainer.setPadding(new Insets(20, 0, 40, 0));
        StackPane.setAlignment(cardsHBox, Pos.CENTER);

        // Action buttons
        Button cancelBtn = new Button("❌ Cancel Subscription");
        Button removeBtn = new Button("🗑 Remove Business Owner");
        Button backBtn = new Button("← Back");

        // Button styling
        setButtonStyle(cancelBtn, "#F4511E");
        setButtonStyle(removeBtn, "#E53935");
        setButtonStyle(backBtn, "#1E88E5");

        // Button actions
        cancelBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Subscription");
            alert.setHeaderText(null);
            alert.setContentText("Subscription canceled successfully");
            alert.showAndWait();

            // Update status
            owner.setStatus("Inactive");
            statusField.setText("Inactive");
        });

        removeBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirm Removal");
            alert.setHeaderText("Remove Business Owner");
            alert.setContentText("Are you sure you want to remove this business owner?");
            
            if (alert.showAndWait().get() == ButtonType.OK) {
                Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                successAlert.setTitle("Removed");
                successAlert.setHeaderText(null);
                successAlert.setContentText("Business owner removed successfully");
                successAlert.showAndWait();

                BusinessOwnerPage.show(stage);
            }
        });

        backBtn.setOnAction(e -> BusinessOwnerPage.show(stage));

        // Button container
        HBox buttonBox = new HBox(20, cancelBtn, removeBtn);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20, 0, 0, 0));

        // Main layout with vertical spacers for centering
        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(40, 40, 60, 40));
        root.setStyle("-fx-background-color: #FAFAFA;");
        
        // Expanding regions for vertical centering
        Region topSpacer = new Region();
        Region bottomSpacer = new Region();
        VBox.setVgrow(topSpacer, Priority.ALWAYS);
        VBox.setVgrow(bottomSpacer, Priority.ALWAYS);
        
        root.getChildren().addAll(
            title,
            topSpacer,
            cardsContainer,
            buttonBox,
            backBtn,
            bottomSpacer
        );

        // Setup scene and stage
        Scene scene = new Scene(root, 1550, 800);
        stage.setScene(scene);
        stage.setTitle("Business Owner Details");
        stage.show();
    }

    private static TextField createReadOnlyField(String value) {
        TextField field = new TextField(value);
        field.setEditable(false);
        field.setStyle("-fx-opacity: 1; -fx-background-color: #f5f5f5;");
        return field;
    }

    private static HBox labeledField(String labelText, TextField field) {
        Label label = new Label(labelText);
        label.setMinWidth(120);
        label.setStyle("-fx-font-weight: bold; -fx-text-fill: #333333;");
        HBox box = new HBox(10, label, field);
        box.setAlignment(Pos.CENTER_LEFT);
        return box;
    }

    private static void setButtonStyle(Button button, String color) {
        button.setStyle("-fx-background-color: " + color +
                "; -fx-text-fill: white; -fx-font-weight: bold; " +
                "-fx-font-size: 14px; -fx-padding: 12 24; -fx-background-radius: 8;");
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: " + color +
                "; -fx-text-fill: white; -fx-font-weight: bold; " +
                "-fx-font-size: 14px; -fx-padding: 12 24; -fx-background-radius: 8; " +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0.5, 0, 2);"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: " + color +
                "; -fx-text-fill: white; -fx-font-weight: bold; " +
                "-fx-font-size: 14px; -fx-padding: 12 24; -fx-background-radius: 8;"));
    }

    private static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}