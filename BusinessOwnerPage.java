package com.prabhat.view;

import javafx.animation.PauseTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

import com.prabhat.controller.busscontroller;
import com.prabhat.model.BusinessOwnerDataAd;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class BusinessOwnerPage {

    private busscontroller bussController = new busscontroller();

    public static void show(Stage stage) {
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

        // Header with fixed widths
        HBox headers = new HBox(20,
                createHeader("Name", 150),
                createHeader("Business Name", 180),
                createHeader("E‑mail", 220),
                createHeader("Contact", 140),
                createHeader("Plan Status", 140),
                createHeader("Actions", 100));
        headers.setPadding(new Insets(15));
        headers.setStyle("-fx-background-color: #E3F2FD; -fx-border-color: #BBDEFB;");
        headers.setAlignment(Pos.CENTER_LEFT);

        VBox rowList = new VBox(10);
        HashMap<String, HBox> rowMap = new HashMap<>();

        // Load dynamic business owner list
        // for(BusinessOwnerDataAd data :
        // bussController.getBussinessData("BussinessOwner")) {

        // HBox row = createRow(stage, data);
        // rowMap.put(data.getEmail().toLowerCase(), row);
        // rowList.getChildren().add(row);

        // }

        // Create dummy data for demonstration
        List<BusinessOwnerDataAd> dummyOwners = createDummyOwners();
        for (BusinessOwnerDataAd owner : dummyOwners) {
            HBox row = createRow(stage, owner);
            // Map by both name and email for better search
            rowMap.put(owner.getOwnerName().toLowerCase(), row);
            rowMap.put(owner.getEmail().toLowerCase(), row);
            rowList.getChildren().add(row);
        }

        ScrollPane scrollPane = new ScrollPane(rowList);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(450);
        scrollPane.setStyle("-fx-background-color: transparent;");

        searchBtn.setOnAction(e -> {
            String query = searchField.getText().toLowerCase().trim();
            if (!query.isEmpty()) {
                boolean found = false;
                // Reset all styles first
                for (int i = 0; i < rowList.getChildren().size(); i++) {
                    ((HBox) rowList.getChildren().get(i)).setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #E0E0E0;");
                }
                
                // Find matching rows
                for (int i = 0; i < rowList.getChildren().size(); i++) {
                    HBox row = (HBox) rowList.getChildren().get(i);
                    // Get name from first label
                    Label nameLabel = (Label) row.getChildren().get(0);
                    String name = nameLabel.getText().toLowerCase();
                    
                    // Get email from third label
                    Label emailLabel = (Label) row.getChildren().get(2);
                    String email = emailLabel.getText().toLowerCase();
                    
                    if (name.contains(query) || email.contains(query)) {
                        row.setStyle("-fx-background-color: #E3F2FD; -fx-background-radius: 10; -fx-border-color: #1976D2;");
                        scrollPane.setVvalue((double) i / rowList.getChildren().size());
                        found = true;
                        break; // Only highlight first match
                    }
                }
                
                if (!found) {
                    showAlert("Not Found", "No matching business owner found.");
                }
            }
        });

        Button backBtn = new Button("← Previous Page");
        styleButton(backBtn, "#1E88E5");
        backBtn.setOnAction(e -> HomePageAd.show(stage));

        VBox root = new VBox(25, topBar, headers, scrollPane, new HBox(backBtn));
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #FAFAFA;");

        stage.setScene(new Scene(root, 1550, 800));
        stage.setTitle("Business Owners");
        stage.show();
    }

    private static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private static List<BusinessOwnerDataAd> createDummyOwners() {
        List<BusinessOwnerDataAd> owners = new ArrayList<>();
        
        // Create owners using setter methods to avoid constructor issues
        BusinessOwnerDataAd owner1 = new BusinessOwnerDataAd();
        owner1.setOwnerName("John Doe");
        owner1.setBusinessName("Tech Solutions");
        owner1.setEmail("john@tech.com");
        owner1.setContact("555-1234");
        owner1.setStatus("Active");
        owners.add(owner1);

        BusinessOwnerDataAd owner2 = new BusinessOwnerDataAd();
        owner2.setOwnerName("Jane Smith");
        owner2.setBusinessName("Cafe Delight");
        owner2.setEmail("jane@cafe.com");
        owner2.setContact("555-5678");
        owner2.setStatus("Expired");
        owners.add(owner2);

        BusinessOwnerDataAd owner3 = new BusinessOwnerDataAd();
        owner3.setOwnerName("Alex Brown");
        owner3.setBusinessName("Design Studio");
        owner3.setEmail("alex@design.io");
        owner3.setContact("555-9012");
        owner3.setStatus("Active");
        owners.add(owner3);

        BusinessOwnerDataAd owner4 = new BusinessOwnerDataAd();
        owner4.setOwnerName("Sarah Johnson");
        owner4.setBusinessName("Fashion Boutique");
        owner4.setEmail("sarah@fashion.co");
        owner4.setContact("555-3456");
        owner4.setStatus("Pending");
        owners.add(owner4);

        BusinessOwnerDataAd owner5 = new BusinessOwnerDataAd();
        owner5.setOwnerName("Mike Williams");
        owner5.setBusinessName("Auto Repair");
        owner5.setEmail("mike@autoshop.net");
        owner5.setContact("555-7890");
        owner5.setStatus("Active");
        owners.add(owner5);

        BusinessOwnerDataAd owner6 = new BusinessOwnerDataAd();
        owner6.setOwnerName("Emily Davis");
        owner6.setBusinessName("Book Haven");
        owner6.setEmail("emily@books.org");
        owner6.setContact("555-2345");
        owner6.setStatus("Expired");
        owners.add(owner6);

        BusinessOwnerDataAd owner7 = new BusinessOwnerDataAd();
        owner7.setOwnerName("David Wilson");
        owner7.setBusinessName("Tech Gadgets");
        owner7.setEmail("david@gadgets.tech");
        owner7.setContact("555-6789");
        owner7.setStatus("Active");
        owners.add(owner7);

        return owners;
    }

    private static Label createHeader(String text, double width) {
        Label lbl = new Label(text);
        lbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
        lbl.setTextFill(Color.web("#0D47A1"));
        lbl.setPrefWidth(width);
        return lbl;
    }

    private static HBox createRow(Stage stage, BusinessOwnerDataAd owner) {
        // Create labels with fixed widths to ensure proper spacing
        Label nameLabel = createFixedWidthLabel(owner.getOwnerName(), 150);
        Label businessLabel = createFixedWidthLabel(owner.getBusinessName(), 180);
        Label emailLabel = createFixedWidthLabel(owner.getEmail(), 220);
        Label contactLabel = createFixedWidthLabel(owner.getContact(), 140);
        Label statusLabel = createFixedWidthLabel(owner.getStatus(), 140);
        
        Button moreBtn = new Button("More >>");
        styleButton(moreBtn, "#1E88E5");

        // Fix navigation to BusinessOwnerDetailsPage
        moreBtn.setOnAction(e -> {
            BusinessOwnerDetailsPage.show(stage, owner);
        });

        HBox row = new HBox(20, nameLabel, businessLabel, emailLabel, contactLabel, statusLabel, moreBtn);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(12));
        row.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #E0E0E0;");
        return row;
    }

    private static Label createFixedWidthLabel(String text, double width) {
        Label lbl = new Label(text);
        lbl.setFont(Font.font("Segoe UI", 13));
        lbl.setTextFill(Color.web("#212121"));
        lbl.setPrefWidth(width);
        lbl.setMaxWidth(width);
        return lbl;
    }

    private static void styleButton(Button btn, String color) {
        btn.setStyle("-fx-background-color: " + color
                + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight:bold;");
        btn.setOnMouseEntered(
                e -> btn.setStyle(btn.getStyle() + " -fx-effect: dropshadow(gaussian,rgba(0,0,0,0.2),8,0.5,0,2);"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + color
                + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight:bold;"));
    }
}