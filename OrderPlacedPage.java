package com.prabhat.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.SVGPath;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class OrderPlacedPage extends Application {

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();

        // Dual color gradient background: deep blue and teal
        root.setStyle(
            "-fx-background-color: linear-gradient(to bottom right, #122249 0%, #21ffe8 100%);"
        );

        VBox mainBox = new VBox(24);
        mainBox.setAlignment(Pos.CENTER);
        mainBox.setPadding(new Insets(60, 20, 30, 20));

        // Circle with glow for the icon
        StackPane circleWrapper = new StackPane();
        Circle circle = new Circle(90);
        circle.setFill(Color.WHITE);
        circle.setEffect(new javafx.scene.effect.DropShadow(16, Color.web("#0D47A1", 0.40)));

        SVGPath checkIcon = new SVGPath();
        checkIcon.setContent("M10 30 L25 45 L50 15");
        checkIcon.setStroke(Color.web("#118ca2"));
        checkIcon.setStrokeWidth(5);
        checkIcon.setFill(Color.web("#16ffe7"));
        checkIcon.setScaleX(1.7);
        checkIcon.setScaleY(1.7);
        checkIcon.setSmooth(true);

        VBox circleContent = new VBox(9, checkIcon);
        circleContent.setAlignment(Pos.CENTER);

        circleWrapper.getChildren().addAll(circle, circleContent);

        // Text: Payment Completed Successfully!! OUTSIDE the circle
        Text successText = new Text("Payment Completed Successfully!!");
        successText.setFill(Color.web("#093957"));
        successText.setFont(Font.font("Segoe UI Semibold", FontWeight.BOLD, 22));
        successText.setStyle("-fx-letter-spacing: 0.5pt;");

        mainBox.getChildren().addAll(circleWrapper, successText);

        // Buttons
        VBox buttonBox = new VBox(14);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(0, 0, 40, 0));

        Button contactButton = new Button("📞 Contact Rider");
        Button backButton = new Button("Back");

        stylePrimaryButton(contactButton);
        stylePrimaryButton(backButton);

        contactButton.setOnAction(e -> {
            contactrider.show(primaryStage); // Navigates to contactrider page
        });

        backButton.setOnAction(e -> {
            homepage.show(primaryStage); // Navigates back to homepage
        });

        buttonBox.getChildren().addAll(contactButton, backButton);

        root.setCenter(mainBox);
        root.setBottom(buttonBox);
        BorderPane.setMargin(buttonBox, new Insets(0, 0, 46, 0));

        Scene scene = new Scene(root, 1550, 800);
        primaryStage.setTitle("Order Placed - NukkadDrop");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void stylePrimaryButton(Button btn) {
        btn.setFont(Font.font("Segoe UI Semibold", FontWeight.BOLD, 18));
        btn.setTextFill(Color.web("#09627c"));
        btn.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 28px;" +
            "-fx-padding: 9 38;" +
            "-fx-cursor: hand;" +
            "-fx-border-color: transparent;" +
            "-fx-effect: dropshadow(gaussian, rgba(33,255,232,.12), 9, 0, 0, 2);"
        );
        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: #21ffe8;" +
            "-fx-text-fill: #122249;" +
            "-fx-background-radius: 28px;" +
            "-fx-padding: 9 38;" +
            "-fx-cursor: hand;" +
            "-fx-border-color: transparent;" +
            "-fx-effect: dropshadow(gaussian, rgba(33, 255, 232, 0.25), 14, 0, 0, 4);"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: white;" +
            "-fx-text-fill: #09627c;" +
            "-fx-background-radius: 28px;" +
            "-fx-padding: 9 38;" +
            "-fx-cursor: hand;" +
            "-fx-border-color: transparent;" +
            "-fx-effect: dropshadow(gaussian, rgba(33,255,232,.12), 9, 0, 0, 2);"
        ));
    }

    public static void show(Stage stage) {
        OrderPlacedPage page = new OrderPlacedPage();
        page.start(stage);
    }
}
