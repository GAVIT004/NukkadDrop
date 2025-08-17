package com.prabhat.view;

import com.prabhat.dao.delivarydao;
import com.prabhat.model.Deliverypart;
import com.prabhat.model.PartnerDataAd;
import com.prabhat.model.PartnerDataAd.Partner;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Delivery_partner_page {

    private static delivarydao delDao = new delivarydao();

    public static void show(Stage stage) {
        Label title = new Label("Delivery Partner Management");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 30));
        title.setStyle("-fx-text-fill: #0D47A1;");
        title.setPadding(new Insets(20, 0, 30, 0));

        // Active Partners Section
        Label activeTitle = new Label("Active Delivery Partners");
        activeTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        activeTitle.setStyle("-fx-text-fill: #1B5E20;");
        
        VBox activeContent = new VBox(15);
        for (Deliverypart partner : delDao.getVerifiedDataList("Delivery Partner")) {
            VBox card = createPartnerCard(stage, partner, true);
            activeContent.getChildren().add(card);
        }
        
        ScrollPane activeScroll = new ScrollPane(activeContent);
        activeScroll.setFitToWidth(true);
        activeScroll.setStyle("-fx-background-color: transparent;");
        activeScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        activeScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        activeScroll.setPrefHeight(500);
        
        VBox activeList = new VBox(10, activeTitle, activeScroll);
        activeList.setPadding(new Insets(20));
        activeList.setStyle(
                "-fx-background-color: #E8F5E9;" +
                "-fx-background-radius: 12;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 6, 0.3, 2, 2);");
        activeList.setPrefWidth(400);

        // Pending Partners Section
        Label pendingTitle = new Label("Pending Verification");
        pendingTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        pendingTitle.setStyle("-fx-text-fill: #EF6C00;");
        
        VBox pendingContent = new VBox(15);
        for (Deliverypart partner : delDao.getUnVerifiedDataList("Delivery Partner")) {
            VBox card = createPartnerCard(stage, partner, false);
            pendingContent.getChildren().add(card);
        }
        
        ScrollPane pendingScroll = new ScrollPane(pendingContent);
        pendingScroll.setFitToWidth(true);
        pendingScroll.setStyle("-fx-background-color: transparent;");
        pendingScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        pendingScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        pendingScroll.setPrefHeight(500);
        
        VBox pendingList = new VBox(10, pendingTitle, pendingScroll);
        pendingList.setPadding(new Insets(20));
        pendingList.setStyle(
                "-fx-background-color: #FFF3E0;" +
                "-fx-background-radius: 12;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 6, 0.3, 2, 2);");
        pendingList.setPrefWidth(400);

        HBox listsContainer = new HBox(40, activeList, pendingList);
        listsContainer.setPadding(new Insets(20));
        listsContainer.setAlignment(Pos.TOP_CENTER);

        Button returnHomeBtn = new Button("Return to Home Page");
        returnHomeBtn.setStyle(
                "-fx-background-color: #1E88E5;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 14;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 8;");
        returnHomeBtn.setOnAction(e -> com.prabhat.view.HomePageAd.show(stage));

        HBox returnBox = new HBox(returnHomeBtn);
        returnBox.setAlignment(Pos.CENTER);
        returnBox.setPadding(new Insets(20));

        VBox root = new VBox(30, title, listsContainer, returnBox);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: #FAFAFA;");

        Scene scene = new Scene(root, 1550, 800);
        stage.setScene(scene);
        stage.setTitle("Delivery Partner Page");
        stage.show();
    }

    private static VBox createPartnerCard(Stage stage, Deliverypart partner, boolean isActive) {
        Label idLabel = new Label("ID: " + partner.getEmail() + "_DeliveryPartner");
        idLabel.setFont(Font.font("Segoe UI", FontWeight.MEDIUM, 14));
        idLabel.setStyle("-fx-text-fill: #555555;");

        Label nameLabel = new Label("Name: " + partner.getUsername());
        nameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
        nameLabel.setStyle("-fx-text-fill: #212121;");

        Button actionButton = new Button(isActive ? "Info" : "Verify");
        actionButton.setStyle(
                "-fx-background-color: " + (isActive ? "#43A047" : "#FB8C00") + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 6 16 6 16;" +
                "-fx-background-radius: 6;");

        actionButton.setOnAction(e -> {
            if (isActive) {
                InfoAd.show(stage, partner);
            } else {
                System.out.println("On verifyAd : "+partner);
                verifyAd.show(stage, partner);
            }
        });

        VBox card = new VBox(10, idLabel, nameLabel, actionButton);
        card.setPadding(new Insets(15));
        card.setAlignment(Pos.TOP_LEFT);
        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-border-color: #E0E0E0;" +
                "-fx-border-radius: 10;" +
                "-fx-background-radius: 10;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.06), 4, 0.2, 2, 2);");
        return card;
    }
}