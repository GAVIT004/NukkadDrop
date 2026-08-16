package com.prabhat.view;

import com.prabhat.model.BusinessOwnerDataAd;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class BusinessOwnerDetailsPage {

    public Parent createScene(Stage stage, BusinessOwnerDataAd owner) {
        // Title
        Label title = new Label("Business Owner Profile");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#1A237E"));

        // Information Grid
        GridPane detailsGrid = new GridPane();
        detailsGrid.setHgap(20);
        detailsGrid.setVgap(15);
        detailsGrid.setPadding(new Insets(20));
        
        detailsGrid.addRow(0, createLabel("Owner Name:", true), createLabel(owner.getOwnerName(), false));
        detailsGrid.addRow(1, createLabel("Company Name:", true), createLabel(owner.getBusinessName(), false));
        detailsGrid.addRow(2, createLabel("Email Address:", true), createLabel(owner.getEmail(), false));
        detailsGrid.addRow(3, createLabel("Contact Number:", true), createLabel(owner.getContact(), false));
        detailsGrid.addRow(4, createLabel("Office Address:", true), createLabel(owner.getAddress() != null ? owner.getAddress() : "N/A", false));

        VBox card = new VBox(20, new Label("Personal Information") {{ setFont(Font.font("Segoe UI", FontWeight.BOLD, 18)); setTextFill(Color.web("#3949AB")); }}, detailsGrid);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-padding: 25; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 10, 0, 0, 5);");

        // Single Back Button
        Button backBtn = new Button("← Back to List");
        backBtn.setStyle("-fx-background-color: #546E7A; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 8;");
        backBtn.setOnAction(e -> stage.getScene().setRoot(new BusinessOwnerPage().createScene(stage)));

        VBox root = new VBox(25, title, card, backBtn);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: #F5F7FA;");

        return new ScrollPane(root) {{ setFitToWidth(true); setStyle("-fx-background-color: transparent;"); }};
    }

    private Label createLabel(String text, boolean isHeader) {
        Label lbl = new Label(text);
        lbl.setFont(Font.font("Segoe UI", isHeader ? FontWeight.BOLD : FontWeight.NORMAL, 14));
        lbl.setTextFill(isHeader ? Color.web("#546E7A") : Color.web("#263238"));
        return lbl;
    }
}