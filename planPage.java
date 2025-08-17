package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;


public class planPage {
    public Scene plaScene;
    public Stage planStage,mainStage;

    // This method builds the full scene with Next and Back navigation
    public Parent createScene(Runnable onNext, Runnable onBack) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #0B1C3E, #1B3A70);");

        // Top NavBar
        HBox navBar = new HBox();
        navBar.setPadding(new Insets(20));
        navBar.setAlignment(Pos.CENTER_LEFT);
        navBar.setStyle("-fx-background-color: #0D1F4B;");

        Text navTitle = new Text("NukkadDrop");
        navTitle.setFill(Color.WHITE);
        navTitle.setFont(Font.font("Arial", 24));
        navBar.getChildren().add(navTitle);

        // Center content box
        VBox centerBox = new VBox(40);
        centerBox.setPadding(new Insets(40));
        centerBox.setAlignment(Pos.TOP_CENTER);

        Text title = new Text("Pricing Plans");
        title.setFont(Font.font("Arial", 50));
        title.setFill(Color.WHITE);

        HBox plansBox = new HBox(40);
        plansBox.setAlignment(Pos.CENTER);

        // Three pricing cards with "Choose Plan" button each
        VBox plan1 = createPlanCard("Free", "1 Month", onNext);
        VBox plan2 = createPlanCardHighlighted("₹349", "6 Months", onNext);
        VBox plan3 = createPlanCard("₹599", "1 Year", onNext);

        plansBox.getChildren().addAll(plan1, plan2, plan3);
        centerBox.getChildren().addAll(title, plansBox);

        // Bottom Navigation buttons
        HBox navButtons = new HBox(20);
        navButtons.setPadding(new Insets(30));
        navButtons.setAlignment(Pos.CENTER_RIGHT);

        // Back button logic
        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> {
            if (onBack != null) onBack.run(); // back logic is passed from main controller
        });
        backBtn.setStyle("-fx-background-color: transparent; -fx-border-color: white; -fx-text-fill: white; -fx-padding: 10 20; -fx-border-radius: 10;");

        // Payment button logic
        Button nextBtn = new Button("Payment");
        nextBtn.setStyle("-fx-background-color: #3479f8ff; -fx-text-fill: white; -fx-font-size: 16px; -fx-background-radius: 10;");
        nextBtn.setOnAction(e -> {
            if (onNext != null) onNext.run(); // go to payment page
        });

        navButtons.getChildren().addAll(backBtn, nextBtn);

        // Final layout
        root.setTop(navBar);
        root.setCenter(centerBox);
        root.setBottom(navButtons);

        return root;
    }

    private VBox createPlanCard(String price, String duration, Runnable onSelect) {
        VBox card = new VBox(20);
        card.setPadding(new Insets(30));
        card.setAlignment(Pos.TOP_CENTER);
        card.setPrefWidth(250);
        card.setPrefHeight(300);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0, 0, 8);");

        Text priceText = new Text(price);
        priceText.setFont(Font.font("Arial", 32));
        priceText.setFill(Color.web("#1E1E1E"));

        Text durationText = new Text(duration);
        durationText.setFont(Font.font("Arial", 18));
        durationText.setFill(Color.web("#1E1E1E"));

        VBox features = new VBox(12);
        features.setAlignment(Pos.CENTER);
        features.getChildren().addAll(
                createFeature("✔ Delivery vehicle access"),
                createFeature("✔ Shopkeeper reach"),
                createFeature("✔ Dashboard analytics")
        );

        Button chooseBtn = new Button("Choose Plan");
        chooseBtn.setStyle("-fx-background-color: #4A8DFF; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 10; -fx-padding: 8 20;");
        chooseBtn.setOnAction(e -> onSelect.run());

        card.getChildren().addAll(priceText, durationText, features, chooseBtn);
        return card;
    }

    private VBox createPlanCardHighlighted(String price, String duration, Runnable onSelect) {
        VBox card = createPlanCard(price, duration, onSelect);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 20; -fx-border-color: #4A8DFF; -fx-border-width: 3; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 10, 0, 0, 10);");
        return card;
    }

    private Text createFeature(String text) {
        Text feature = new Text(text);
        feature.setFont(Font.font("Arial", 14));
        feature.setFill(Color.web("#333"));
        return feature;
    }
}
