package com.prabhat.view;

import com.prabhat.model.Deliverypart;
import com.prabhat.model.PartnerDataAd;
import com.prabhat.model.PartnerDataAd.Partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class InfoAd {

    public static void show(Stage stage, Deliverypart partner) {
        Label title = new Label("Delivery Partner Info Page");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 30));
        title.setTextFill(Color.web("#0D47A1"));
        title.setPadding(new Insets(10, 0, 30, 0));

        ImageView avatar = new ImageView("https://cdn-icons-png.flaticon.com/512/149/149071.png");
        avatar.setFitHeight(100);
        avatar.setFitWidth(100);
        avatar.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 6, 0.2, 2, 2);");

        TextField name = createReadOnlyField(partner.getUsername());
        TextField email = createReadOnlyField(partner.getEmail());
        TextField contact = createReadOnlyField(partner.getPhoneno());

        VBox infoBox = new VBox(15,
                labeledField("Name:", name),
                labeledField("Email:", email),
                labeledField("Contact:", contact));
        infoBox.setPrefWidth(400);

        HBox profileSection = new HBox(40, avatar, infoBox);
        profileSection.setAlignment(Pos.CENTER_LEFT);
        profileSection.setPadding(new Insets(20));
        profileSection.setStyle(
                "-fx-background-color: #E3F2FD; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0.3, 2, 2);");

        Label rating = new Label("Rating: ★★★★☆");
        rating.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 14));
        Button licenseBtn = new Button("View Driving License");
        licenseBtn.setStyle(
                "-fx-background-color: #43A047; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 6 14 6 14;");
        licenseBtn.setPrefWidth(180);

        VBox licenseBox = new VBox(15, rating, licenseBtn);
        licenseBox.setAlignment(Pos.TOP_LEFT);
        licenseBox.setPadding(new Insets(15));
        licenseBox.setStyle("-fx-background-color: #E8F5E9; -fx-background-radius: 12;");
        licenseBox.setPrefWidth(300);

        Label vehicleLabel = new Label("Vehicle Details");
        vehicleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        vehicleLabel.setTextFill(Color.web("#0D47A1"));

        TextField vehicleType = createReadOnlyField("Bike");
        TextField vehicleNumber = createReadOnlyField("MH12AB1234");

        VBox vehicleInfoBox = new VBox(15,
                vehicleLabel,
                labeledField("Type:", vehicleType),
                labeledField("Number:", vehicleNumber));
        vehicleInfoBox.setPadding(new Insets(15));
        vehicleInfoBox.setStyle("-fx-background-color: #FFF3E0; -fx-background-radius: 12;");
        vehicleInfoBox.setPrefWidth(300);

        HBox middleSection = new HBox(40, licenseBox, vehicleInfoBox);
        middleSection.setAlignment(Pos.CENTER_LEFT);

        Label historyLabel = new Label("Delivery History");
        historyLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        historyLabel.setTextFill(Color.web("#0D47A1"));

        VBox historyList = new VBox(10,
                createHistoryItem("Laptop", "Pune", "2025-07-15", "Completed"),
                createHistoryItem("Book", "Mumbai", "2025-07-12", "Incomplete"));
        historyList.setPadding(new Insets(10));

        VBox historyBox = new VBox(10, historyLabel, historyList);
        historyBox.setPadding(new Insets(20));
        historyBox.setStyle("-fx-background-color: #FBE9E7; -fx-background-radius: 12;");

        Label feedbackLabel = new Label("Delivery Partner Feedback");
        feedbackLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        feedbackLabel.setTextFill(Color.web("#0D47A1"));

        Label feedbackText = new Label("Great platform! Easy to use and manage deliveries.");
        feedbackText.setWrapText(true);
        feedbackText.setStyle(
                "-fx-background-color: #E1F5FE; -fx-padding: 12; -fx-background-radius: 10; -fx-font-size: 13;");

        VBox feedbackBox = new VBox(10, feedbackLabel, feedbackText);
        feedbackBox.setPadding(new Insets(20));
        feedbackBox.setStyle("-fx-background-color: #FFFFFF; -fx-background-radius: 12; -fx-border-color: #BBDEFB;");

        Button removeButton = new Button("Remove Delivery Partner");
        removeButton.setStyle("-fx-background-color: #EF5350; -fx-text-fill: white; -fx-font-weight: bold;");
        removeButton.setPrefWidth(200);

        Button returnHomeButton = new Button("Previous Page");
        returnHomeButton.setStyle("-fx-background-color: #1E88E5; -fx-text-fill: white; -fx-font-weight: bold;");
        returnHomeButton.setPrefWidth(160);

        removeButton.setOnAction(e -> {
            PartnerDataAd.removeDeliveryPartner(partner); // Ensure this method matches your implementation
            RemovedpartnerPopupAd.show(partner.getUsername());
            Delivery_partner_page.show(stage);
        });

        returnHomeButton.setOnAction(e -> Delivery_partner_page.show(stage));

        HBox buttonBox = new HBox(20, removeButton, returnHomeButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        buttonBox.setPadding(new Insets(10));

        VBox content = new VBox(30,
                title,
                profileSection,
                middleSection,
                historyBox,
                feedbackBox,
                buttonBox);
        content.setPadding(new Insets(40));
        content.setStyle("-fx-background-color: #FAFAFA;");
        content.setAlignment(Pos.TOP_CENTER);

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color:transparent;");

        Scene scene = new Scene(scrollPane, 1550, 800);
        stage.setScene(scene);
        stage.setTitle("Delivery Partner Info");
        stage.show();
    }

    private static TextField createReadOnlyField(String value) {
        TextField field = new TextField(value);
        field.setEditable(false);
        field.setFocusTraversable(false);
        field.setStyle("-fx-opacity: 1; -fx-background-color: #f5f5f5;");
        return field;
    }

    private static HBox labeledField(String labelText, TextField field) {
        Label label = new Label(labelText);
        label.setFont(Font.font("Segoe UI", FontWeight.MEDIUM, 13));
        label.setMinWidth(100);
        HBox box = new HBox(10, label, field);
        box.setAlignment(Pos.CENTER_LEFT);
        return box;
    }

    private static VBox createHistoryItem(String product, String location, String date, String status) {
        Label productLabel = new Label("Product: " + product);
        Label locationLabel = new Label("Location: " + location);
        Label dateLabel = new Label("Date: " + date);
        Label statusLabel = new Label("Status: " + status);
        statusLabel.setTextFill(status.equalsIgnoreCase("Completed") ? Color.web("#388E3C") : Color.web("#F57C00"));

        VBox item = new VBox(4, productLabel, locationLabel, dateLabel, statusLabel);
        item.setStyle(
                "-fx-background-color: white; -fx-padding: 12; -fx-background-radius: 10; -fx-border-color: #E0E0E0;");
        return item;
    }

}
