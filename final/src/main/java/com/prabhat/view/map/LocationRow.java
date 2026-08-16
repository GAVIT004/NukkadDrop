package com.prabhat.view.map;

import java.util.function.Consumer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;

/**
 * Represents a single row in the form with location text field and Google Maps button
 */
public class LocationRow extends HBox {
    
    private TextField locationField;
    private Button googleMapsButton;
    private Button deleteButton;
    
    public LocationRow(String label, String pickup, String delivery, Consumer<LocationRow> onDelete) {
        setupLayout();
        createComponentsForRoute(label, pickup, delivery, onDelete);
    }

    public LocationRow(String initialLocation, Consumer<LocationRow> onDelete) {
        setupLayout();
        createComponents(initialLocation, onDelete);
        setupEventHandlers();
    }
    // Add this to LocationRow.java
public String getLocationText() {
    String text = locationField.getText();
    return text.replace("Pickup: ", "").replace("Destination: ", "").trim();
}
    
    private void setupLayout() {
        setSpacing(10);
        setPadding(new Insets(15));
        setAlignment(Pos.CENTER_LEFT);
        setStyle(
            "-fx-background-color: white; " +
            "-fx-background-radius: 8px; " +
            "-fx-border-color: #e2e8f0; -fx-border-width: 1px; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 3, 0, 0, 1);"
        );
    }

    private void createComponentsForRoute(String label, String pickup, String delivery, Consumer<LocationRow> onDelete) {
        // IMPROVED: Robust null/empty checking
        String p = (pickup == null || pickup.equals("null") || pickup.isEmpty() || pickup.equalsIgnoreCase("N/A")) ? "N/A" : pickup;
        String d = (delivery == null || delivery.equals("null") || delivery.isEmpty() || delivery.equalsIgnoreCase("N/A")) ? "N/A" : delivery;
        
        Label iconLabel = new Label("📍");
        iconLabel.setStyle("-fx-font-size: 18px;");
        
        Label lbl = new Label(label);
        lbl.setPrefWidth(80);
        lbl.setStyle("-fx-font-weight: bold; -fx-text-fill: #64748b;");

        // The display string - shows "N/A" if data is missing rather than "Unknown Pickup"
        locationField = new TextField(p + " ➔ " + d);
        locationField.setEditable(false);
        locationField.setStyle("-fx-background-color: #f8fafc; -fx-padding: 10px; -fx-font-weight: bold; -fx-text-fill: #1e293b;");
        
        googleMapsButton = new Button("🚀 Start Delivery");
        googleMapsButton.setStyle(
            "-fx-background-color: #2563EB; " +
            "-fx-text-fill: white; " +
            "-fx-font-weight: bold; " +
            "-fx-background-radius: 6px; " +
            "-fx-padding: 10px 16px; " +
            "-fx-cursor: hand;"
        );
        
        // Inside LocationRow.java, within the createComponentsForRoute method

googleMapsButton.setOnAction(e -> {
    // 1. Check for invalid or missing data
    if (p.equals("N/A") || d.equals("N/A") || p.isEmpty() || d.isEmpty()) {
        showAlert("Missing Info", "Route details are incomplete.");
        return;
    }
    
    // 2. Call the updated GoogleMapsOpener method
    // This will now use the URL structure: .../dir/ORIGIN/DESTINATION
    try {
        GoogleMapsOpener.openWithDirections(p, d);
    } catch (Exception ex) {
        showAlert("Error", "Could not open route: " + ex.getMessage());
        ex.printStackTrace();
    }
});
        
        deleteButton = new Button("✕");
        deleteButton.setStyle("-fx-background-color: #ea4335; -fx-text-fill: white; -fx-background-radius: 50%; -fx-padding: 5px 10px;");
        deleteButton.setOnAction(e -> onDelete.accept(this));
        
        getChildren().addAll(iconLabel, lbl, locationField, googleMapsButton, deleteButton);
        HBox.setHgrow(locationField, Priority.ALWAYS);
    }
    
    private void createComponents(String initialLocation, Consumer<LocationRow> onDelete) {
        Label iconLabel = new Label("📍");
        iconLabel.setStyle("-fx-font-size: 18px;");
        
        locationField = new TextField(initialLocation);
        locationField.setPromptText("Enter location...");
        
        googleMapsButton = new Button("🗺 Check on Map");
        googleMapsButton.setStyle("-fx-background-color: #4285f4; -fx-text-fill: white; -fx-background-radius: 6px; -fx-padding: 10px 16px;");
        
        deleteButton = new Button("✕");
        deleteButton.setStyle("-fx-background-color: #ea4335; -fx-text-fill: white; -fx-background-radius: 50%; -fx-padding: 5px 10px;");
        deleteButton.setOnAction(e -> onDelete.accept(this));
        
        getChildren().addAll(iconLabel, locationField, googleMapsButton, deleteButton);
        HBox.setHgrow(locationField, Priority.ALWAYS);
    }
    
    private void setupEventHandlers() {
        googleMapsButton.setOnAction(e -> openLocationInGoogleMaps());
        locationField.setOnAction(e -> openLocationInGoogleMaps());
    }
    
    private void openLocationInGoogleMaps() {
        String location = locationField.getText().trim();
        if (location.isEmpty()) return;
        try {
            GoogleMapsOpener.openInGoogleMaps(location);
        } catch (Exception ex) {
            showAlert("Error", "Could not open map.");
        }
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}