package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class FillDeliveryInfo {

    public Parent createScene(Stage stage) {
        StackPane root = new StackPane();
        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #0b1437, #1e2c6f);" + // dark blue gradient background
                "-fx-font-family: 'Segoe UI', 'Inter', Arial, sans-serif;"
        );

        VBox card = new VBox(22);
        card.setAlignment(Pos.TOP_CENTER);
        card.setPadding(new Insets(34));
        card.setMaxWidth(620);
        card.setStyle(
                """
                -fx-background-color: rgba(15, 33, 82, 0.85);
                -fx-background-radius: 22;
                -fx-border-radius: 22;
                -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.35), 14, 0.2, 0, 7);
                """
        );

        // Title and Back Button
        Button backBtn = new Button("← Back");
        backBtn.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 14));
        backBtn.setTextFill(Color.web("#1e90ff")); // Dodger Blue
        backBtn.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: #1e90ff;" +
                "-fx-border-radius: 12;" +
                "-fx-padding: 6 18;" +
                "-fx-cursor: hand;"
        );
        backBtn.setOnMouseEntered(e -> backBtn.setStyle(
                "-fx-background-color: #1e90ff;" +
                "-fx-text-fill: white;" +
                "-fx-border-radius: 12;" +
                "-fx-padding: 6 18;" +
                "-fx-cursor: hand;"
        ));
        backBtn.setOnMouseExited(e -> backBtn.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: #1e90ff;" +
                "-fx-text-fill: #1e90ff;" +
                "-fx-border-radius: 12;" +
                "-fx-padding: 6 18;" +
                "-fx-cursor: hand;"
        ));
        backBtn.setOnAction(e -> {
            notification_bo notifPage = new notification_bo();
            Scene notifScene = new Scene(notifPage.createScene(stage), 1550, 800);
            stage.setScene(notifScene);
        });

        HBox topBar = new HBox(backBtn);
        topBar.setAlignment(Pos.TOP_LEFT);

        Label title = new Label("🚚 Fill Delivery Info");
        title.setFont(Font.font("Inter", FontWeight.BOLD, 22));
        title.setTextFill(Color.WHITE);
        title.setAlignment(Pos.CENTER);

        // Section: Pickup Info
        Label pickupLabel = new Label("📍 Pickup & Delivery Info");
        pickupLabel.setFont(Font.font("Inter", FontWeight.BOLD, 18));
        pickupLabel.setTextFill(Color.web("#a3c1ff"));

        Text pickupAddr = new Text("Pick-Up Address");
        pickupAddr.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 14));
        pickupAddr.setFill(Color.web("#c8d6ff"));

        TextField pickupField = new TextField();
        styleTextFieldDarkBlue(pickupField);
        pickupField.setPromptText("Enter your pickup address");

        Text location = new Text("Customer Address");
        location.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 14));
        location.setFill(Color.web("#c8d6ff"));
        

        TextField deliverToField = new TextField();
        styleTextFieldDarkBlue(deliverToField);
        deliverToField.setPromptText("Enter Customer Address");

        VBox pickupBox = new VBox(12, pickupLabel, pickupAddr, pickupField, location, deliverToField);
        pickupBox.setPadding(new Insets(14));
        pickupBox.setStyle(
                "-fx-background-color: #162b61;" +  // deeper dark blue box
                "-fx-background-radius: 14;"
        );

        // Section: Product Details
        Label productLabel = new Label("📦 Product Details");
        productLabel.setFont(Font.font("Inter", FontWeight.BOLD, 18));
        productLabel.setTextFill(Color.web("#a3c1ff"));

        Text description = new Text("Add Description about product");
        description.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 14));
        description.setFill(Color.web("#c8d6ff"));

        TextField descriptionField = new TextField();
        styleTextFieldDarkBlue(descriptionField);
        descriptionField.setPromptText("e.g., 20L Milk Can (fragile)");

        TextField specialInstructions = new TextField();
        styleTextFieldDarkBlue(specialInstructions);
        specialInstructions.setPromptText("Any  special delivery instructions?");

        Label weightLabel = new Label("Quantity / Weight:");
        weightLabel.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 15));
        weightLabel.setTextFill(Color.web("#c8d6ff"));

        ToggleGroup vehicleGroup = new ToggleGroup();
        HBox vehicleBox = new HBox(20,
                createVehicleOption("🏍️", "Bike", "Up to 10kg", "₹75", vehicleGroup),
                createVehicleOption("🚗", "Car", "10–160kg", "₹150", vehicleGroup),
                createVehicleOption("🚚", "Mini Truck", "100kg+", "₹300", vehicleGroup)
        );
        vehicleBox.setAlignment(Pos.CENTER);

        VBox productBox = new VBox(12, productLabel, description, descriptionField, weightLabel, vehicleBox, specialInstructions);
        productBox.setPadding(new Insets(14));
        productBox.setStyle(
                "-fx-background-color: #162b61;" +
                "-fx-background-radius: 14;"
        );

        // Delivery Info Summary
        Label infoLabel = new Label("📍 Distance: 6.2 km   ⏱ ETA: 20 min   💸 Cost: ₹150");
        infoLabel.setFont(Font.font("Inter", FontWeight.NORMAL, 15));
        infoLabel.setTextFill(Color.web("#bdd7ff"));
        infoLabel.setStyle("-fx-alignment: center;");

        VBox infoCard = new VBox(infoLabel);
        infoCard.setAlignment(Pos.CENTER);
        infoCard.setPadding(new Insets(14));
        infoCard.setStyle(
                "-fx-background-color: #184085;" +
                "-fx-background-radius: 14;"
        );

        // Button
        Button findPartnerBtn = new Button("Find Partner");
        findPartnerBtn.setStyle(
                "-fx-background-color: #1e90ff;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 12;" +
                "-fx-cursor: hand;"
        );
        findPartnerBtn.setPrefWidth(180);
        findPartnerBtn.setOnMouseEntered(e -> findPartnerBtn.setStyle(
                "-fx-background-color: #63b3ff;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 12;" +
                "-fx-cursor: hand;"
        ));
        findPartnerBtn.setOnMouseExited(e -> findPartnerBtn.setStyle(
                "-fx-background-color: #1e90ff;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 12;" +
                "-fx-cursor: hand;"
        ));
        findPartnerBtn.setOnAction(e -> {

            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Partner Found Successfully!");
            alert.setHeaderText(null);
            alert.showAndWait();
        });

        card.getChildren().addAll(
                topBar,
                title,
                pickupBox,
                productBox,
                infoCard,
                findPartnerBtn
        );

        root.getChildren().add(card);
        return root;
    }

    private VBox createVehicleOption(String icon, String type, String weight, String price, ToggleGroup group) {
        Label iconLabel = new Label(icon);
        iconLabel.setStyle("-fx-font-size: 26px;");

        RadioButton radio = new RadioButton(type + "\n" + weight + "\n" + price);
        radio.setToggleGroup(group);
        radio.setStyle("-fx-font-size: 13px; -fx-text-fill: #dde9ff;");
        radio.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 13));

        VBox box = new VBox(7, iconLabel, radio);
        box.setPadding(new Insets(12));
        box.setAlignment(Pos.CENTER);
        box.setPrefWidth(130);
        box.setStyle(
                """
                -fx-border-color: #3a6ed8;
                -fx-background-color: #164391;
                -fx-border-radius: 12;
                -fx-background-radius: 12;
                -fx-cursor: hand;
                """
        );

        box.setOnMouseEntered(e -> box.setStyle(
                """
                -fx-border-color: #1e90ff;
                -fx-background-color: #1e90ffaa;
                -fx-border-radius: 12;
                -fx-background-radius: 12;
                -fx-cursor: hand;
                """
        ));
        box.setOnMouseExited(e -> box.setStyle(
                """
                -fx-border-color: #3a6ed8;
                -fx-background-color: #164391;
                -fx-border-radius: 12;
                -fx-background-radius: 12;
                -fx-cursor: hand;
                """
        ));

        // Select radio when box clicked for better UX:
        box.setOnMouseClicked(e -> {
            radio.setSelected(true);
        });

        return box;
    }

    private void styleTextFieldDarkBlue(TextField tf) {
        tf.setStyle(
                "-fx-background-color: #1e3257;" +
                "-fx-text-fill: #d9e8fb;" +
                "-fx-prompt-text-fill: #9cbbe3;" +
                "-fx-background-radius: 10;" +
                "-fx-border-radius: 10;" +
                "-fx-border-color: #3a6ed8;" +
                "-fx-border-width: 1.7;" +
                "-fx-font-size: 15;" +
                "-fx-padding: 10 12 10 12;"
        );
        tf.focusedProperty().addListener((obs, oldV, newV) -> {
            if (newV) {
                tf.setStyle(
                        "-fx-background-color: #1e3257;" +
                        "-fx-text-fill: #d9e8fb;" +
                        "-fx-prompt-text-fill: #9cbbe3;" +
                        "-fx-background-radius: 10;" +
                        "-fx-border-radius: 10;" +
                        "-fx-border-color: #1e90ff;" +
                        "-fx-border-width: 2.6;" +
                        "-fx-font-size: 15;" +
                        "-fx-padding: 10 12 10 12;"
                );
            } else {
                tf.setStyle(
                        "-fx-background-color: #1e3257;" +
                        "-fx-text-fill: #d9e8fb;" +
                        "-fx-prompt-text-fill: #9cbbe3;" +
                        "-fx-background-radius: 10;" +
                        "-fx-border-radius: 10;" +
                        "-fx-border-color: #3a6ed8;" +
                        "-fx-border-width: 1.7;" +
                        "-fx-font-size: 15;" +
                        "-fx-padding: 10 12 10 12;"
                );
            }
        });
    }
}
