package com.prabhat.view.map;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.util.function.Consumer;

/**
 * Represents a single row in the form with location text field and Google Maps button
 */
public class LocationRow  extends HBox {
    
    private TextField locationField;
    private Button googleMapsButton;
    private Button deleteButton;
    
    public LocationRow(String initialLocation, Consumer<LocationRow> onDelete) {
        setupLayout();
        createComponents(initialLocation, onDelete);
        setupEventHandlers();
    }
    
    private void setupLayout() {
        setSpacing(10);
        setPadding(new Insets(15));
        setAlignment(Pos.CENTER_LEFT);
        setStyle(
            "-fx-background-color: white; " +
            "-fx-background-radius: 8px; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 3, 0, 0, 1);"
        );
    }
    
    private void createComponents(String initialLocation, Consumer<LocationRow> onDelete) {
        // Location icon
        Label iconLabel = new Label("📍");
        iconLabel.setStyle("-fx-font-size: 18px;");
        
        // Location text field
        locationField = new TextField(initialLocation);
        locationField.setPromptText("Enter location (e.g., Empire State Building, New York)");
        locationField.setPrefWidth(350);
        locationField.setStyle(
            "-fx-background-color: #f8f9fa; " +
            "-fx-border-color: #dadce0; " +
            "-fx-border-radius: 6px; " +
            "-fx-background-radius: 6px; " +
            "-fx-padding: 10px; " +
            "-fx-font-size: 14px;"
        );
        
        // Focus styling
        locationField.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                locationField.setStyle(
                    "-fx-background-color: white; " +
                    "-fx-border-color: #4285f4; " +
                    "-fx-border-width: 2px; " +
                    "-fx-border-radius: 6px; " +
                    "-fx-background-radius: 6px; " +
                    "-fx-padding: 9px; " +
                    "-fx-font-size: 14px;"
                );
            } else {
                locationField.setStyle(
                    "-fx-background-color: #f8f9fa; " +
                    "-fx-border-color: #dadce0; " +
                    "-fx-border-radius: 6px; " +
                    "-fx-background-radius: 6px; " +
                    "-fx-padding: 10px; " +
                    "-fx-font-size: 14px;"
                );
            }
        });
        
        // Google Maps button
        googleMapsButton = new Button("🗺 Check on Google Map");
        googleMapsButton.setStyle(
            "-fx-background-color: #4285f4; " +
            "-fx-text-fill: white; " +
            "-fx-font-weight: bold; " +
            "-fx-background-radius: 6px; " +
            "-fx-padding: 10px 16px; " +
            "-fx-font-size: 12px; " +
            "-fx-cursor: hand;"
        );
        
        // Hover effect for Google Maps button
        googleMapsButton.setOnMouseEntered(e -> 
            googleMapsButton.setStyle(
                "-fx-background-color: #3367d6; " +
                "-fx-text-fill: white; " +
                "-fx-font-weight: bold; " +
                "-fx-background-radius: 6px; " +
                "-fx-padding: 10px 16px; " +
                "-fx-font-size: 12px; " +
                "-fx-cursor: hand;"
            )
        );
        
        googleMapsButton.setOnMouseExited(e -> 
            googleMapsButton.setStyle(
                "-fx-background-color: #4285f4; " +
                "-fx-text-fill: white; " +
                "-fx-font-weight: bold; " +
                "-fx-background-radius: 6px; " +
                "-fx-padding: 10px 16px; " +
                "-fx-font-size: 12px; " +
                "-fx-cursor: hand;"
            )
        );
        
        // Delete button
        deleteButton = new Button("✕");
        deleteButton.setStyle(
            "-fx-background-color: #ea4335; " +
            "-fx-text-fill: white; " +
            "-fx-font-weight: bold; " +
            "-fx-background-radius: 50%; " +
            "-fx-padding: 8px 12px; " +
            "-fx-font-size: 12px; " +
            "-fx-cursor: hand;"
        );
        deleteButton.setOnAction(e -> onDelete.accept(this));
        
        // Add components to the row
        getChildren().addAll(iconLabel, locationField, googleMapsButton, deleteButton);
        
        // Make location field grow to fill available space
        HBox.setHgrow(locationField, Priority.ALWAYS);
    }
    
    private void setupEventHandlers() {
        // Google Maps button click handler
        googleMapsButton.setOnAction(e -> openLocationInGoogleMaps());
        
        // Enter key in text field also opens Google Maps
        locationField.setOnAction(e -> openLocationInGoogleMaps());
    }
    
    private void openLocationInGoogleMaps() {
        String location = locationField.getText().trim();
        
        if (location.isEmpty()) {
            showAlert("No Location", "Please enter a location first.");
            return;
        }
        
        try {
            GoogleMapsOpener.openInGoogleMaps(location);
            
            // Visual feedback - briefly change button color
            googleMapsButton.setText("✓ Opening...");
            googleMapsButton.setStyle(
                "-fx-background-color: #34a853; " +
                "-fx-text-fill: white; " +
                "-fx-font-weight: bold; " +
                "-fx-background-radius: 6px; " +
                "-fx-padding: 10px 16px; " +
                "-fx-font-size: 12px;"
            );
            
            // Reset button after 2 seconds
            javafx.animation.Timeline timeline = new javafx.animation.Timeline(
                new javafx.animation.KeyFrame(
                    javafx.util.Duration.seconds(2),
                    event -> {
                        googleMapsButton.setText("🗺 Check on Google Map");
                        googleMapsButton.setStyle(
                            "-fx-background-color: #4285f4; " +
                            "-fx-text-fill: white; " +
                            "-fx-font-weight: bold; " +
                            "-fx-background-radius: 6px; " +
                            "-fx-padding: 10px 16px; " +
                            "-fx-font-size: 12px; " +
                            "-fx-cursor: hand;"
                        );
                    }
                )
            );
            timeline.play();
            
        } catch (Exception ex) {
            showAlert("Error", "Could not open Google Maps: " + ex.getMessage());
        }
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    public String getLocation() {
        return locationField.getText().trim();
    }
    
    public void setLocation(String location) {
        locationField.setText(location);
    }
}