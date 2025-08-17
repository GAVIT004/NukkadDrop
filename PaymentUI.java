package com.prabhat.view;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class PaymentUI extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Main layout
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #0D47A1;"); // Dark blue background

        // Central box
        VBox centerBox = new VBox(20);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(30));
        centerBox.setMaxSize(400, 400); // Make it square

        // Styling with rounded corners and shadow
        centerBox.setStyle(
                "-fx-background-color: white; " +
                        "-fx-background-radius: 20; " +
                        "-fx-border-radius: 20;");
        centerBox.setEffect(new DropShadow(15, Color.GRAY));

        // Title
        Label title = new Label("Choose Payment Method");
        title.setFont(Font.font("Segoe UI", 22));
        title.setStyle("-fx-text-fill: #0D47A1;");

        // Payment options
        ToggleGroup paymentGroup = new ToggleGroup();
        RadioButton phonePe = createStyledRadio("PhonePe", paymentGroup);
        RadioButton googlePay = createStyledRadio("Google Pay", paymentGroup);
        RadioButton paytm = createStyledRadio("Paytm", paymentGroup);
        RadioButton upi = createStyledRadio("UPI", paymentGroup);

        VBox radioBox = new VBox(15, phonePe, googlePay, paytm, upi);
        radioBox.setAlignment(Pos.CENTER_LEFT);

        // Buttons
        Button proceed = new Button("Proceed to Payment");
        proceed.setStyle(
                "-fx-background-color: #1E88E5; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 8;");
        proceed.setOnAction(e -> {
            RadioButton selected = (RadioButton) paymentGroup.getSelectedToggle();
            if (selected != null) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION,
                        "Redirecting to " + selected.getText() + " payment gateway...");
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Please select a payment method.");
                alert.showAndWait();
            }
        });

        Button back = new Button("Back");
        back.setStyle(
                "-fx-background-color: #6ea49fff; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 8;");
        back.setOnAction(e -> System.out.println("Navigating back..."));

        HBox buttonBox = new HBox(20, back, proceed);
        buttonBox.setAlignment(Pos.CENTER);

        // Add all to centerBox
        centerBox.getChildren().addAll(title, radioBox, buttonBox);
        root.setCenter(centerBox);

        // Final Scene
        Scene scene = new Scene(root, 1550, 800);
        primaryStage.setTitle("Payment UI");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private RadioButton createStyledRadio(String text, ToggleGroup group) {
        RadioButton rb = new RadioButton(text);
        rb.setToggleGroup(group);
        rb.setStyle("-fx-font-size: 16px; -fx-text-fill: #333;");
        return rb;
    }

}
