package com.prabhat.view.map;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;

public class LocationFormApp {
    
    private VBox formContainer;
    private List<LocationRow> locationRows;

    public VBox getContent() {
        return createLocation(new Stage()); // You may pass the real primary stage if needed
    }
    

    public VBox createLocation(Stage primaryStage) {
        primaryStage.setTitle("Location Form - Google Maps Integration");
        primaryStage.setMinWidth(600);
        primaryStage.setMinHeight(500);
        
        locationRows = new ArrayList<>();
        
        VBox root = new VBox();
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        // Create header
        VBox header = createHeader();
        // root.getChildren.add(header);
        
        // Create form container
        ScrollPane scrollPane = createFormContainer();
        // root.setCenter(scrollPane);
        
        // Create footer with add button
        HBox footer = createFooter();
        // root.setBottom(footer);

        root.getChildren().addAll(header, scrollPane, footer);
        
        // Add some initial location rows
        addInitialRows();
        
        return root;
        // Scene scene = new Scene(root, 700, 600);
        // primaryStage.setScene(scene);
        // primaryStage.show();
    }
    
    private VBox createHeader() {
        VBox header = new VBox(10);
        header.setPadding(new Insets(20));
        header.setStyle("-fx-background-color: #4285f4;");
        
        Label titleLabel = new Label("Location Form");
        titleLabel.setStyle("-fx-text-fill: white; -fx-font-size: 24px; -fx-font-weight: bold;");
        
        Label subtitleLabel = new Label("Enter locations and click 'Check on Google Map' to open them in Google Chrome");
        subtitleLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");
        
        header.getChildren().addAll(titleLabel, subtitleLabel);
        return header;
    }
    
    private ScrollPane createFormContainer() {
        formContainer = new VBox(15);
        formContainer.setPadding(new Insets(20));
        
        ScrollPane scrollPane = new ScrollPane(formContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
        
        return scrollPane;
    }
    
    private HBox createFooter() {
        HBox footer = new HBox(10);
        footer.setPadding(new Insets(20));
        footer.setAlignment(Pos.CENTER);
        footer.setStyle("-fx-background-color: white; -fx-border-color: #dadce0; -fx-border-width: 1 0 0 0;");
        
        Button addRowButton = new Button("+ Add New Location");
        addRowButton.setStyle(
            "-fx-background-color: #34a853; " +
            "-fx-text-fill: white; " +
            "-fx-font-weight: bold; " +
            "-fx-background-radius: 8px; " +
            "-fx-padding: 12px 24px; " +
            "-fx-font-size: 14px;"
        );
        addRowButton.setOnAction(e -> addNewLocationRow());
        
        Button clearAllButton = new Button("Clear All");
        clearAllButton.setStyle(
            "-fx-background-color: #ea4335; " +
            "-fx-text-fill: white; " +
            "-fx-font-weight: bold; " +
            "-fx-background-radius: 8px; " +
            "-fx-padding: 12px 24px; " +
            "-fx-font-size: 14px;"
        );
       
        
        footer.getChildren().addAll(addRowButton, clearAllButton);
        return footer;
    }

    String location = "Pune";
    
    private void addInitialRows() {
        // Add some sample locations
        String[] sampleLocations = {
            location
            
        };
        
        for (String location : sampleLocations) {
            addLocationRow(location);
        }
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
    
   
    
    // public static void main(String[] args) {
    //     launch(args);
    // }
}