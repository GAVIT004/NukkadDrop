package com.prabhat.view;

import com.prabhat.controller.shocontroller;
import com.prabhat.model.shopmodel;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class contactrider extends Application {
    private shopmodel shopModel=new shopmodel();
    private shocontroller Shocontroller=new shocontroller();

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: white;");

        // === Side Panels ===
        VBox leftBar = new VBox();
        leftBar.setPrefWidth(100);
        leftBar.setStyle("-fx-background-color: #0D47A1;");
        root.setLeft(leftBar);

        VBox rightBar = new VBox();
        rightBar.setPrefWidth(100);
        rightBar.setStyle("-fx-background-color: #0D47A1;");
        root.setRight(rightBar);

        // === Main Info Card ===
        VBox card = new VBox(25);
        card.setPadding(new Insets(30));
        card.setAlignment(Pos.CENTER);
        card.setMaxWidth(400);
        card.setStyle(
                "-fx-background-color: #0D47A1;" +
                        "-fx-background-radius: 20;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0.2, 0, 4);");

        // === Title ===
        Text title = new Text("Delivery Info");
        title.setFill(Color.WHITE);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 32));

        // === Rider Details ===
        VBox riderDetails = new VBox(15);
        riderDetails.setAlignment(Pos.CENTER_LEFT);
        riderDetails.setPadding(new Insets(22, 0, 0, 22));

        Text name = new Text("Rider Name: Pawan Kumar");
        Text contact = new Text("Contact No: 91xxxxxxxxx");
        Text vehicle = new Text("Vehicle Details: XYZ");

        for (Text t : new Text[] { name, contact, vehicle }) {
            t.setFill(Color.WHITE);
            t.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        }

        riderDetails.getChildren().addAll(name, contact, vehicle);

        // === Buttons ===
        Button backButton = new Button("Back");
        Button confirmButton = new Button("✅ Confirm Delivery");

        styleWhiteButton(backButton);
        styleWhiteButton(confirmButton);
        backButton.setOnAction(e -> {
            homepage.show(primaryStage);
        });

        // === Confirm Button Functionality ===
        confirmButton.setOnAction(e -> showDeliveryPopup(primaryStage));

        HBox buttonBox = new HBox(20, backButton, confirmButton);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(30, 0, 0, 0));

        card.getChildren().addAll(title, riderDetails, buttonBox);

        StackPane centerPane = new StackPane(card);
        centerPane.setPadding(new Insets(30));
        root.setCenter(centerPane);

        Scene scene = new Scene(root, 1550, 800);
        primaryStage.setTitle("Rider Info - NukkadDrop");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void styleWhiteButton(Button button) {
        button.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        button.setTextFill(Color.web("#0D47A1"));
        button.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 10 20;" +
                        "-fx-cursor: hand;");
    }

    private void showDeliveryPopup(Stage mainStage) {
        Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Delivery Confirmation");

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        Label msg = new Label("✅ Product is Delivered");
        msg.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        msg.setTextFill(Color.web("#0D47A1"));

        TextArea feedbackArea = new TextArea();
        feedbackArea.setPromptText("Write your feedback here...");
        feedbackArea.setPrefRowCount(4);
        feedbackArea.setWrapText(true);

        Button submitBtn = new Button("Submit Feedback");
        styleWhiteButton(submitBtn);

        Label status = new Label();
        status.setTextFill(Color.GREEN);
        status.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        submitBtn.setOnAction(e -> {
            String feedback = feedbackArea.getText().trim();
            if (!feedback.isEmpty()) {
                shopModel.FeedbackArea(feedbackArea);
                status.setText("✅ Feedback submitted successfully!");
                Shocontroller.adduserrequest(shopModel);
                feedbackArea.clear();

                // Close popup
                Stage popupStage = (Stage) submitBtn.getScene().getWindow();
                popupStage.close();

                // Navigate to homepage
                homepage.show(mainStage);
            } else {
                status.setText("❗ Please write some feedback.");
                status.setTextFill(Color.RED);
            }
        });

        layout.getChildren().addAll(msg, feedbackArea, submitBtn, status);

        Scene popupScene = new Scene(layout, 350, 300);
        popup.setScene(popupScene);
        popup.showAndWait();
    }

    public static void show(Stage stage) {
        contactrider riderPage = new contactrider();
        riderPage.start(stage);
    }

}