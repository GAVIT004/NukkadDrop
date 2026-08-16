package com.prabhat.view;

import java.util.List;

import com.prabhat.controller.busscontroller;
import com.prabhat.model.BusinessOwnerDataAd;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class BusinessOwnerPage {

    private busscontroller bussController = new busscontroller();

    public Parent createScene(Stage stage) {
        Label title = new Label("Business Owners / Subscribers");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 26));
        title.setTextFill(Color.web("#0D47A1"));

        TextField searchField = new TextField();
        searchField.setPromptText("Search by name...");
        searchField.setPrefWidth(250);
        Button searchBtn = new Button("Search");
        styleButton(searchBtn, "#1E88E5");

        HBox topBar = new HBox(title, new Region(), new HBox(10, searchField, searchBtn));
        HBox.setHgrow(topBar.getChildren().get(1), Priority.ALWAYS);
        topBar.setPadding(new Insets(15));

        // Removed "Plan Status" section
        HBox headers = new HBox(20,
                createHeader("Name", 150),
                createHeader("Company Name", 200),
                createHeader("E‑mail", 220),
                createHeader("Contact", 140),
                createHeader("Actions", 100));
        headers.setPadding(new Insets(15));
        headers.setStyle("-fx-background-color: #E3F2FD; -fx-border-color: #BBDEFB;");
        headers.setAlignment(Pos.CENTER_LEFT);

        VBox rowList = new VBox(10);
        List<BusinessOwnerDataAd> owners = bussController.getBussinessData();

        if (owners != null) {
            for (BusinessOwnerDataAd owner : owners) {
                rowList.getChildren().add(createRow(stage, owner));
            }
        }

        ScrollPane scrollPane = new ScrollPane(rowList);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(450);
        scrollPane.setStyle("-fx-background-color: transparent;");

        searchBtn.setOnAction(e -> {
            String query = searchField.getText().toLowerCase().trim();
            rowList.getChildren().clear(); // Clear current view
            
            if (query.isEmpty()) {
                // If query is empty, show all owners again
                if (owners != null) {
                    for (BusinessOwnerDataAd owner : owners) {
                        rowList.getChildren().add(createRow(stage, owner));
                    }
                }
            } else {
                // Otherwise, show only matches
                if (owners != null) {
                    for (BusinessOwnerDataAd owner : owners) {
                        // Check if fields are not null before calling toLowerCase()
                        String name = (owner.getOwnerName() != null) ? owner.getOwnerName().toLowerCase() : "";
                        String email = (owner.getEmail() != null) ? owner.getEmail().toLowerCase() : "";
                        
                        if (name.contains(query) || email.contains(query)) {
                            rowList.getChildren().add(createRow(stage, owner));
                        }
                    }
                }
            }
        });

        Button backBtn = new Button("← Previous Page");
        styleButton(backBtn, "#1E88E5");
        backBtn.setOnAction(e -> stage.getScene().setRoot(new HomePageAd().createScene(stage)));

        VBox root = new VBox(25, topBar, headers, scrollPane, new HBox(backBtn));
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #FAFAFA;");

        return root;
    }

    private static HBox createRow(Stage stage, BusinessOwnerDataAd owner) {
    Button moreBtn = new Button("More >>");
    styleButton(moreBtn, "#1E88E5");
    
    // NAVIGATION LOGIC
    moreBtn.setOnAction(e -> {
        // Replace 'BusinessOwnerDetailsPage' with your actual detail page class
        stage.getScene().setRoot(new BusinessOwnerDetailsPage().createScene(stage, owner));
    });

    HBox row = new HBox(20,
        createFixedWidthLabel(owner.getOwnerName(), 150),
        createFixedWidthLabel(owner.getBusinessName(), 200),
        createFixedWidthLabel(owner.getEmail(), 220),
        createFixedWidthLabel(owner.getContact(), 140),
        moreBtn
    );
    row.setAlignment(Pos.CENTER_LEFT);
    row.setPadding(new Insets(12));
    row.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #E0E0E0;");
    return row;
}

    private static Label createHeader(String text, double width) {
        Label lbl = new Label(text);
        lbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
        lbl.setTextFill(Color.web("#0D47A1"));
        lbl.setPrefWidth(width);
        return lbl;
    }

    private static Label createFixedWidthLabel(String text, double width) {
        Label lbl = new Label(text != null ? text : "N/A");
        lbl.setFont(Font.font("Segoe UI", 13));
        lbl.setPrefWidth(width);
        return lbl;
    }

    private static void styleButton(Button btn, String color) {
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight:bold;");
    }
}