package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class DeliveryMapPage_DP {

    private final String pickupLat;
    private final String pickupLng;
    private final String dropLat;
    private final String dropLng;

    private static final String GOOGLE_MAPS_API_KEY = "AIzaSyDQqxX-3DoOuE-F17V4mJXFx_37DLMKKvw"; // Replace this

    public DeliveryMapPage_DP(String pickupLat, String pickupLng, String dropLat, String dropLng) {
        this.pickupLat = pickupLat;
        this.pickupLng = pickupLng;
        this.dropLat = dropLat;
        this.dropLng = dropLng;
    }

    // 🔹 Call this to open the Map Page dynamically in a new window
    public void showMap() {
        Stage stage = new Stage();
        VBox root = getContent();
        Scene scene = new Scene(root, 1550, 800);
        stage.setScene(scene);
        stage.setTitle("NukkadDrop - Delivery Route Map");
        stage.show();
    }

    public VBox getContent() {
        VBox box = new VBox(20);
        box.setAlignment(Pos.TOP_CENTER);
        box.setPadding(new Insets(20));

        Label title = new Label("🗺 Delivery Route Map");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));

        String defaultPickupLat = pickupLat != null ? pickupLat : "18.5195";
        String defaultPickupLng = pickupLng != null ? pickupLng : "73.8553";
        String defaultDropLat = dropLat != null ? dropLat : "18.5260";
        String defaultDropLng = dropLng != null ? dropLng : "73.8740";

        String mapUrl = String.format(
                "https://maps.googleapis.com/maps/api/staticmap?" +
                        "size=700x400" +
                        "&markers=color:red|label:P|%s,%s" +
                        "&markers=color:blue|label:D|%s,%s" +
                        "&path=color:0x0000ff|weight:4|%s,%s|%s,%s" +
                        "&key=%s",
                defaultPickupLat, defaultPickupLng,
                defaultDropLat, defaultDropLng,
                defaultPickupLat, defaultPickupLng,
                defaultDropLat, defaultDropLng,
                GOOGLE_MAPS_API_KEY
        );

        Image mapImage = new Image(mapUrl, true);
        mapImage.errorProperty().addListener((obs, wasError, isError) -> {
            if (isError) {
                System.out.println("❌ Failed to load map image from: " + mapUrl);
            }
        });

        ImageView imageView = new ImageView(mapImage);
        imageView.setPreserveRatio(true);
        imageView.setFitWidth(700);

        Button finalStopBtn = new Button("✅ Final Stop");
        finalStopBtn.setStyle("-fx-background-color: linear-gradient(to right, #00c853, #43a047);"
                + "-fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold;"
                + "-fx-background-radius: 25; -fx-padding: 10 20 10 20;");
        finalStopBtn.setOnAction(e -> showPaymentPopup());

        box.getChildren().addAll(title, imageView, finalStopBtn);
        return box;
    }

    private void showPaymentPopup() {
        Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Payment Confirmation");

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        Label msg = new Label("Choose Payment Method:");
        msg.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));

        Button qrButton = new Button("📷 UPI QR");
        qrButton.setStyle("-fx-background-color: #2c7be5; -fx-text-fill: white; -fx-font-weight: bold;"
                + "-fx-background-radius: 18; -fx-padding: 8 20 8 20;");
        Button cashButton = new Button("💵 Paid (Cash)");
        cashButton.setStyle("-fx-background-color: #fbbf24; -fx-text-fill: black; -fx-font-weight: bold;"
                + "-fx-background-radius: 18; -fx-padding: 8 20 8 20;");

        qrButton.setOnAction(e -> {
            popup.close();
            showQRPopup();
        });
        cashButton.setOnAction(e -> {
            popup.close();
            showConfirmationPopup();
        });

        layout.getChildren().addAll(msg, qrButton, cashButton);
        popup.setScene(new Scene(layout, 320, 200));
        popup.show();
    }

    private void showQRPopup() {
        Stage qrStage = new Stage();
        qrStage.initModality(Modality.APPLICATION_MODAL);
        qrStage.setTitle("Scan QR to Pay");

        VBox box = new VBox(15);
        box.setPadding(new Insets(20));
        box.setAlignment(Pos.CENTER);

        Label label = new Label("Scan the QR Code to complete payment:");
        label.setFont(Font.font(14));

        Image qr = new Image("https://api.qrserver.com/v1/create-qr-code/?data=upi://pay&size=200x200");
        ImageView qrView = new ImageView(qr);

        Button done = new Button("✅ Payment Done");
        done.setStyle("-fx-background-color: #198754; -fx-text-fill: white; -fx-font-weight: bold;"
                + "-fx-background-radius: 20; -fx-padding: 8 20 8 20;");
        done.setOnAction(e -> {
            qrStage.close();
            showConfirmationPopup();
        });

        box.getChildren().addAll(label, qrView, done);
        qrStage.setScene(new Scene(box, 320, 350));
        qrStage.show();
    }

    private void showConfirmationPopup() {
        Stage confirm = new Stage();
        confirm.initModality(Modality.APPLICATION_MODAL);
        confirm.setTitle("Payment Received");

        VBox box = new VBox(20);
        box.setPadding(new Insets(30));
        box.setAlignment(Pos.CENTER);

        Circle circle = new Circle(40);
        circle.setFill(Color.web("#4CAF50"));

        Label tick = new Label("✔");
        tick.setTextFill(Color.BLACK);
        tick.setFont(Font.font("Segoe UI", FontWeight.BOLD, 40));

        StackPane icon = new StackPane(circle, tick);

        Label msg = new Label("Payment Received Successfully!");
        msg.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        msg.setTextFill(Color.DARKGREEN);

        box.getChildren().addAll(icon, msg);

        confirm.setScene(new Scene(box, 320, 280));
        confirm.show();

        new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ignored) {}
            javafx.application.Platform.runLater(() -> {
                confirm.close();
                WelcomePage_DP.loadPage(new AssignedDeliveriesPage_DP().getContent());
            });
        }).start();
    }
}