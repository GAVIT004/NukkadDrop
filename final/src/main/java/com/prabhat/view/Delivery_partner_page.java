package com.prabhat.view;

import java.util.List;
import java.util.stream.Collectors;

import com.prabhat.dao.delivarydao;
import com.prabhat.model.Deliverypart;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Delivery_partner_page {

    private static delivarydao delDao = new delivarydao();
    private VBox partnerListContent;
    private List<Deliverypart> allPartners;

    public Parent createScene(Stage stage) {
        Label title = new Label("All Delivery Partners");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 30));
        title.setStyle("-fx-text-fill: #0D47A1;");

        // --- Search Bar and Button ---
        TextField searchField = new TextField();
        searchField.setPromptText("Search by name or email...");
        searchField.setPrefWidth(300);
        
        Button searchBtn = new Button("Search");
        searchBtn.setStyle("-fx-background-color: #0D47A1; -fx-text-fill: white; -fx-font-weight: bold;");
        
        // Search triggered ONLY on button click
        searchBtn.setOnAction(e -> filterPartners(searchField.getText().toLowerCase().trim(), stage));

        HBox searchBox = new HBox(10, searchField, searchBtn);
        searchBox.setAlignment(Pos.CENTER);
        searchBox.setPadding(new Insets(10, 0, 10, 0));

        partnerListContent = new VBox(15);
        partnerListContent.setPadding(new Insets(20));

        // Initial fetch
        allPartners = delDao.getAllDeliveryPartners();
        renderList(allPartners, stage);
        
        ScrollPane scrollPane = new ScrollPane(partnerListContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setPrefHeight(500);
        
        VBox mainListContainer = new VBox(10, scrollPane);
        mainListContainer.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 6, 0.3, 2, 2);");
        mainListContainer.setMaxWidth(800);

        Button returnHomeBtn = new Button("Return to Home Page");
        returnHomeBtn.setStyle("-fx-background-color: #1E88E5; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 8;");
        returnHomeBtn.setOnAction(e -> stage.getScene().setRoot(new HomePageAd().createScene(stage)));

        VBox root = new VBox(20, title, searchBox, mainListContainer, returnHomeBtn);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #FAFAFA;");

        return root;
    }

    private void renderList(List<Deliverypart> partners, Stage stage) {
        partnerListContent.getChildren().clear();
        for (Deliverypart partner : partners) {
            partnerListContent.getChildren().add(createPartnerCard(stage, partner));
        }
    }

    private void filterPartners(String query, Stage stage) {
        if (query.isEmpty()) {
            renderList(allPartners, stage);
        } else {
            List<Deliverypart> filtered = allPartners.stream()
                .filter(p -> (p.getUsername() != null && p.getUsername().toLowerCase().contains(query)) ||
                             (p.getEmail() != null && p.getEmail().toLowerCase().contains(query)))
                .collect(Collectors.toList());
            renderList(filtered, stage);
        }
    }

    private static VBox createPartnerCard(Stage stage, Deliverypart partner) {
        Label idLabel = new Label("Email: " + partner.getEmail());
        idLabel.setFont(Font.font("Segoe UI", FontWeight.MEDIUM, 12));
        
        Label nameLabel = new Label("Name: " + (partner.getUsername() != null ? partner.getUsername() : "N/A"));
        nameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));

        Button infoBtn = new Button("View Info");
        infoBtn.setStyle("-fx-background-color: #1E88E5; -fx-text-fill: white; -fx-background-radius: 6;");
        infoBtn.setOnAction(e -> stage.getScene().setRoot(new InfoAd().createScene(stage, partner)));

        HBox cardContent = new HBox(20, new VBox(nameLabel, idLabel), infoBtn);
        cardContent.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(cardContent.getChildren().get(0), Priority.ALWAYS);

        VBox card = new VBox(10, cardContent);
        card.setPadding(new Insets(15));
        card.setStyle("-fx-background-color: white; -fx-border-color: #E0E0E0; -fx-border-radius: 10; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.06), 4, 0.2, 2, 2);");
        return card;
    }
}