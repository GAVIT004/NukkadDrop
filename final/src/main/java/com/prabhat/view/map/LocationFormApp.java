package com.prabhat.view.map;

import java.util.ArrayList;
import java.util.List;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LocationFormApp {
    
    private VBox formContainer;
    private List<LocationRow> locationRows;
    private String pickupLoc;
    private String deliveryLoc;

    public LocationFormApp(String pickupLoc, String deliveryLoc) {
        this.pickupLoc = (pickupLoc == null || pickupLoc.equals("null") || pickupLoc.isEmpty()) ? "Unknown Pickup" : pickupLoc;
        this.deliveryLoc = (deliveryLoc == null || deliveryLoc.equals("null") || deliveryLoc.isEmpty()) ? "Unknown Destination" : deliveryLoc;
    }

    public LocationFormApp() {
        this.pickupLoc = "Unknown Pickup";
        this.deliveryLoc = "Unknown Destination";
    }

    public VBox getContent() {
        return createLocation(new Stage());
    }

    public VBox createLocation(Stage primaryStage) {
        locationRows = new ArrayList<>();
        
        VBox root = new VBox();
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        VBox header = createHeader();
        ScrollPane scrollPane = createFormContainer();
        HBox footer = createFooter();

        root.getChildren().addAll(header, scrollPane, footer);
        
        addInitialRows(this.pickupLoc, this.deliveryLoc);
        
        return root;
    }
    
    private VBox createHeader() {
        VBox header = new VBox(10);
        header.setPadding(new Insets(25));
        header.setStyle("-fx-background-color: #3498db;"); 
        
        Label titleLabel = new Label("Location Form");
        titleLabel.setStyle("-fx-text-fill: white; -fx-font-size: 24px; -fx-font-weight: bold;");
        
        Label subtitleLabel = new Label("Review the delivery route and manage locations.");
        subtitleLabel.setStyle("-fx-text-fill: #e0e0e0; -fx-font-size: 14px;");
        
        header.getChildren().addAll(titleLabel, subtitleLabel);
        return header;
    }
    
    private ScrollPane createFormContainer() {
        formContainer = new VBox(15);
        formContainer.setPadding(new Insets(25));
        
        ScrollPane scrollPane = new ScrollPane(formContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
        scrollPane.setPrefHeight(300);
        
        return scrollPane;
    }
    
    private HBox createFooter() {
        HBox footer = new HBox(15);
        footer.setPadding(new Insets(20));
        footer.setAlignment(Pos.CENTER);
        footer.setStyle("-fx-background-color: white; -fx-border-color: #e2e8f0; -fx-border-width: 1 0 0 0;");
        
        Button addRowButton = new Button("+ Add New Location");
        addRowButton.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6px; -fx-padding: 10px 20px; -fx-cursor: hand;");
        addRowButton.setOnAction(e -> addNewLocationRow());
        
        // NEW: Show Full Route Button
        Button routeButton = new Button("🚀 Show Full Route");
        routeButton.setStyle("-fx-background-color: #9b59b6; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6px; -fx-padding: 10px 20px; -fx-cursor: hand;");
        routeButton.setOnAction(e -> {
            if (locationRows.size() >= 2) {
                String pickup = locationRows.get(0).getLocationText();
                String destination = locationRows.get(1).getLocationText();
                try {
                    GoogleMapsOpener.openWithDirections(pickup, destination);
                } catch (Exception ex) {
                    showError("Error", "Could not open route: " + ex.getMessage());
                }
            } else {
                showError("Missing Info", "Please ensure you have at least a pickup and destination row.");
            }
        });
        
        Button clearAllButton = new Button("Clear All");
        clearAllButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6px; -fx-padding: 10px 20px; -fx-cursor: hand;");
        clearAllButton.setOnAction(e -> clearAllRows());
        
        footer.getChildren().addAll(addRowButton, routeButton, clearAllButton);
        return footer;
    }

    private void addInitialRows(String pickup, String delivery) {
        addLocationRow("Pickup: " + pickup);
        addLocationRow("Destination: " + delivery);
    }
    
    private void addNewLocationRow() {
        addLocationRow("");
    }
    
    private void addLocationRow(String initialLocation) {
        LocationRow locationRow = new LocationRow(initialLocation, this::removeLocationRow);
        locationRows.add(locationRow);
        formContainer.getChildren().add(locationRow);
    }
    
    private void removeLocationRow(LocationRow row) {
        locationRows.remove(row);
        formContainer.getChildren().remove(row);
    }

    private void clearAllRows() {
        locationRows.clear();
        formContainer.getChildren().clear();
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}