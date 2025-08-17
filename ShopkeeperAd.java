package com.prabhat.view;

import javafx.animation.PauseTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

public class ShopkeeperAd {

    private static List<HBox> shopkeeperRows = new ArrayList<>();
    private static List<String> shopkeeperNames = new ArrayList<>();
    private static VBox rowList;
    private static ScrollPane scrollPane; // For scrolling to matched row

    public static void show(Stage stage) {
        Label title = new Label("Shopkeepers");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 26));
        title.setTextFill(Color.web("#0D47A1"));

        TextField searchField = new TextField();
        searchField.setPromptText("Search by name...");
        searchField.setPrefWidth(250);
        Button searchBtn = new Button("Search");
        styleButton(searchBtn, "#1E88E5");

        HBox searchBox = new HBox(10, searchField, searchBtn);
        searchBox.setAlignment(Pos.CENTER_RIGHT);

        HBox headers = new HBox(20,
                createHeader("Avatar", 80),
                createHeader("Name", 130),
                createHeader("Shop Name", 150),
                createHeader("Address", 200),
                createHeader("Contact", 120),
                createHeader("Email", 220),
                new Label("") // More >>
        );
        headers.setPadding(new Insets(15));
        headers.setStyle("-fx-background-color: #E3F2FD; -fx-border-color: #BBDEFB;");
        headers.setAlignment(Pos.CENTER_LEFT);

        rowList = new VBox(10);
        shopkeeperRows.clear();
        shopkeeperNames.clear();

        addShopkeeper("Ravi Sharma", "9876543210", "ravi@shopmail.com", "Ravi Mart", "123 Main St", stage);
        addShopkeeper("Priya Verma", "9123456780", "priya@localmart.in", "Priya's Local Mart", "Green Avenue", stage);
        addShopkeeper("Aman Khan", "9012345678", "aman@bazaarzone.com", "Bazaar Zone", "Sector 21", stage);

        scrollPane = new ScrollPane(rowList);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setPrefHeight(450);

        Button backBtn = new Button("← Previous Page");
        backBtn.setOnAction(e -> HomePageAd.show(stage));
        styleButton(backBtn, "#1E88E5");

        HBox backBox = new HBox(backBtn);
        backBox.setAlignment(Pos.CENTER_RIGHT);
        backBox.setPadding(new Insets(20, 0, 0, 0));

        VBox root = new VBox(25, title, searchBox, headers, scrollPane, backBox);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #FAFAFA;");

        Scene scene = new Scene(root, 1550, 800);
        stage.setScene(scene);
        stage.setTitle("Shopkeeper List");
        stage.show();

        searchBtn.setOnAction(e -> {
            String query = searchField.getText().toLowerCase().trim();
            highlightMatch(query);
        });
    }

    private static void addShopkeeper(String name, String contact, String email, String shopName, String address,
            Stage stage) {
        Label nameLabel = new Label(name);
        Label shopNameLabel = new Label(shopName);
        Label addressLabel = new Label(address);
        Label contactLabel = new Label(contact);
        Label emailLabel = new Label(email);
        Button moreBtn = new Button("More >>");

        nameLabel.setPrefWidth(130);
        shopNameLabel.setPrefWidth(150);
        addressLabel.setPrefWidth(200);
        contactLabel.setPrefWidth(120);
        emailLabel.setPrefWidth(220);

        styleCell(nameLabel);
        styleCell(shopNameLabel);
        styleCell(addressLabel);
        styleCell(contactLabel);
        styleCell(emailLabel);
        styleButton(moreBtn, "#1E88E5");

        moreBtn.setOnAction(e -> {
            ShopkeeperInfoPageAd.show(stage, name, contact, email);
        });

        ImageView avatar = new ImageView("https://cdn-icons-png.flaticon.com/512/9131/9131529.png");
        avatar.setFitWidth(40);
        avatar.setFitHeight(40);

        StackPane avatarBox = new StackPane(avatar);
        avatarBox.setPrefWidth(80);

        HBox row = new HBox(20, avatarBox, nameLabel, shopNameLabel, addressLabel, contactLabel, emailLabel, moreBtn);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(12));
        row.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #E0E0E0;");
        rowList.getChildren().add(row);

        shopkeeperRows.add(row);
        shopkeeperNames.add(name.toLowerCase());
    }

    private static void highlightMatch(String query) {
        for (int i = 0; i < shopkeeperNames.size(); i++) {
            HBox row = shopkeeperRows.get(i);
            String name = shopkeeperNames.get(i);
            if (name.contains(query)) {
                // Scroll to matched row
                final int index = i;
                row.layoutBoundsProperty().addListener((obs, oldVal, newVal) -> {
                    double rowY = row.getBoundsInParent().getMinY();
                    double totalHeight = rowList.getHeight();
                    scrollPane.setVvalue(rowY / totalHeight);
                });

                // Highlight the row
                row.setStyle("-fx-background-color: #E3F2FD; -fx-background-radius: 10; -fx-border-color: #1976D2;");
                PauseTransition pause = new PauseTransition(Duration.seconds(3));
                pause.setOnFinished(e -> row.setStyle(
                        "-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #E0E0E0;"));
                pause.play();

                break; // Highlight only first match
            }
        }
    }

    private static Label createHeader(String text, double width) {
        Label label = new Label(text);
        label.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
        label.setTextFill(Color.web("#0D47A1"));
        label.setPrefWidth(width);
        return label;
    }

    private static void styleCell(Label label) {
        label.setFont(Font.font("Segoe UI", 13));
        label.setTextFill(Color.web("#212121"));
    }

    private static void styleButton(Button button, String color) {
        button.setStyle("-fx-background-color: " + color
                + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold;");
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: " + color
                + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0.5, 0, 2);"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: " + color
                + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold;"));
    }
}
