package com.prabhat.view.map;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

/**
 * A simpler version of the location form with just basic functionality
 */
public class SimpleLocationForm extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Simple Location Form");
        
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        // Title
        Label titleLabel = new Label("Location Form");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        // Create location rows
        VBox formRows = new VBox(15);
        
        // Add 5 location rows
        for (int i = 1; i <= 5; i++) {
            HBox row = createLocationRow("Location " + i + ":");
            formRows.getChildren().add(row);
        }
        
        root.getChildren().addAll(titleLabel, formRows);
        
        Scene scene = new Scene(root, 1550, 800);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private HBox createLocationRow(String labelText) {
        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(10));
        row.setStyle("-fx-background-color: white; -fx-background-radius: 8px;");
        
        // Label
        Label label = new Label(labelText);
        label.setPrefWidth(100);
        label.setStyle("-fx-font-weight: bold;");
        
        // Text field
        TextField locationField = new TextField();
        locationField.setPromptText("Enter location");
        locationField.setPrefWidth(300);
        
        // Button
        Button mapButton = new Button("Check on Google Map");
        mapButton.setStyle(
            "-fx-background-color: #4285f4; " +
            "-fx-text-fill: white; " +
            "-fx-font-weight: bold;"
        );
        
        mapButton.setOnAction(e -> {
            String location = locationField.getText().trim();
            if (!location.isEmpty()) {
                try {
                    GoogleMapsOpener.openInGoogleMaps(location);
                } catch (Exception ex) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setContentText("Could not open Google Maps: " + ex.getMessage());
                    alert.showAndWait();
                }
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("No Location");
                alert.setContentText("Please enter a location first.");
                alert.showAndWait();
            }
        });
        
        row.getChildren().addAll(label, locationField, mapButton);
        return row;
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}