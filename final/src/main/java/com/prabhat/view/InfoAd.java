package com.prabhat.view;

import java.awt.Desktop;
import java.net.URI;

import com.prabhat.model.Deliverypart;
import com.prabhat.model.PartnerDataAd;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class InfoAd {

    public Parent createScene(Stage stage, Deliverypart partner) {
        Label title = new Label("Delivery Partner Info Page");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 30));
        title.setTextFill(Color.web("#0D47A1"));
        title.setPadding(new Insets(10, 0, 30, 0));

        ImageView avatar = new ImageView("https://cdn-icons-png.flaticon.com/512/149/149071.png");
        avatar.setFitHeight(100);
        avatar.setFitWidth(100);
        avatar.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 6, 0.2, 2, 2);");

        // Using correct model getters
        TextField name = createReadOnlyField(partner.getUsername());
        TextField email = createReadOnlyField(partner.getEmail());
        TextField contact = createReadOnlyField(partner.getContact()); // Maps to 'mobile'
        TextField address = createReadOnlyField(partner.getAddress());

        VBox infoBox = new VBox(15,
                labeledField("Name:", name),
                labeledField("Email:", email),
                labeledField("Contact:", contact),
                labeledField("Address:", address));
        infoBox.setPrefWidth(400);

        HBox profileSection = new HBox(40, avatar, infoBox);
        profileSection.setAlignment(Pos.CENTER_LEFT);
        profileSection.setPadding(new Insets(20));
        profileSection.setStyle("-fx-background-color: #E3F2FD; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0.3, 2, 2);");

        // Vehicle & License sections
        TextField vehicleType = createReadOnlyField(partner.getVehicleType());
        TextField vehicleNumber = createReadOnlyField(partner.getVehicleNo());
        
        Button licenseBtn = new Button("View Driving License");
        licenseBtn.setStyle("-fx-background-color: #43A047; -fx-text-fill: white; -fx-font-weight: bold;");
        licenseBtn.setPrefWidth(180);
        licenseBtn.setOnAction(e -> {
            try {
                if (partner.getLicenseImgUrl() != null && !partner.getLicenseImgUrl().isEmpty()) {
                    Desktop.getDesktop().browse(new URI(partner.getLicenseImgUrl()));
                }
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        VBox licenseBox = new VBox(15, new Label("Rating: ★★★★☆") {{ setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 14)); }}, licenseBtn);
        licenseBox.setStyle("-fx-background-color: #E8F5E9; -fx-background-radius: 12; -fx-padding: 15;");

        VBox vehicleInfoBox = new VBox(15, new Label("Vehicle Details") {{ setFont(Font.font("Segoe UI", FontWeight.BOLD, 18)); setTextFill(Color.web("#0D47A1")); }},
                                    labeledField("Type:", vehicleType), labeledField("Number:", vehicleNumber));
        vehicleInfoBox.setStyle("-fx-background-color: #FFF3E0; -fx-background-radius: 12; -fx-padding: 15;");

        HBox middleSection = new HBox(40, licenseBox, vehicleInfoBox);

        // Buttons
        Button removeButton = new Button("Remove Delivery Partner");
        removeButton.setStyle("-fx-background-color: #EF5350; -fx-text-fill: white; -fx-font-weight: bold;");
        removeButton.setOnAction(e -> {
            PartnerDataAd.removeDeliveryPartner(partner);
            stage.getScene().setRoot(new Delivery_partner_page().createScene(stage));
        });

        Button returnHomeButton = new Button("Previous Page");
        returnHomeButton.setStyle("-fx-background-color: #1E88E5; -fx-text-fill: white; -fx-font-weight: bold;");
        returnHomeButton.setOnAction(e -> stage.getScene().setRoot(new Delivery_partner_page().createScene(stage)));

        HBox buttonBox = new HBox(20, removeButton, returnHomeButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);

        VBox content = new VBox(30, title, profileSection, middleSection, buttonBox);
        content.setPadding(new Insets(40));
        content.setAlignment(Pos.TOP_CENTER);
        content.setStyle("-fx-background-color: #FAFAFA;");

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        return scrollPane;
    }

    private static TextField createReadOnlyField(String value) {
        TextField field = new TextField(value == null ? "N/A" : value);
        field.setEditable(false);
        field.setFocusTraversable(false);
        field.setStyle("-fx-opacity: 1; -fx-background-color: #f5f5f5;");
        return field;
    }

    private static HBox labeledField(String labelText, TextField field) {
        Label label = new Label(labelText);
        label.setMinWidth(100);
        return new HBox(10, label, field);
    }
}