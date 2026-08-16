package com.prabhat.view;

import java.util.List;

import com.prabhat.controller.shocontroller;
import com.prabhat.model.shopmodel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ShopkeeperAd {

    private shocontroller controller = new shocontroller();
    private VBox rowList;

    public Parent createScene(Stage stage) {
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
                new Label("Actions"));
        headers.setPadding(new Insets(15));
        headers.setStyle("-fx-background-color: #E3F2FD; -fx-border-color: #BBDEFB;");
        headers.setAlignment(Pos.CENTER_LEFT);

        rowList = new VBox(10);
        
        List<shopmodel> shopkeepers = controller.getAllShopkeepers();
        if (shopkeepers != null) {
            for (shopmodel sk : shopkeepers) {
                rowList.getChildren().add(createRow(stage, sk));
            }
        }

        ScrollPane scrollPane = new ScrollPane(rowList);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setPrefHeight(450);

        searchBtn.setOnAction(e -> {
            String query = searchField.getText().toLowerCase().trim();
            rowList.getChildren().clear();
            if (shopkeepers != null) {
                for (shopmodel sk : shopkeepers) {
                    // Example: if your model has getOwnerName()
                    if (sk.getOwnerName() != null && sk.getOwnerName().toLowerCase().contains(query)) {
                        rowList.getChildren().add(createRow(stage, sk));
                    }
                }
            }
        });

        Button backBtn = new Button("← Previous Page");
        styleButton(backBtn, "#1E88E5");
        backBtn.setOnAction(e -> stage.getScene().setRoot(new HomePageAd().createScene(stage)));

        VBox root = new VBox(25, title, searchBox, headers, scrollPane, new HBox(backBtn));
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #FAFAFA;");
        return root;
    }

    private HBox createRow(Stage stage, shopmodel sk) {
        ImageView avatar = new ImageView("https://cdn-icons-png.flaticon.com/512/9131/9131529.png");
        avatar.setFitWidth(40); avatar.setFitHeight(40);
        StackPane avatarBox = new StackPane(avatar);
        avatarBox.setPrefWidth(80);

        Button moreBtn = new Button("More >>");
        styleButton(moreBtn, "#1E88E5");
        moreBtn.setOnAction(e -> { stage.getScene().setRoot(new ShopkeeperInfoPageAd().createScene(stage, sk));});

        HBox row = new HBox(20, 
        avatarBox,
        styleCell(new Label(sk.getOwnerName()), 130), // Was getName()
        styleCell(new Label(sk.getShopName()), 150),
        styleCell(new Label(sk.getAddress()), 200),
        styleCell(new Label(sk.getPhoneno()), 120),    // Was getContact()
        styleCell(new Label(sk.getEmail()), 220),
        moreBtn
    );
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(12));
        row.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #E0E0E0;");
        return row;
    }

    private Label createHeader(String text, double width) {
        Label lbl = new Label(text);
        lbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
        lbl.setTextFill(Color.web("#0D47A1"));
        lbl.setPrefWidth(width);
        return lbl;
    }

    private Label styleCell(Label label, double width) {
        label.setPrefWidth(width);
        label.setFont(Font.font("Segoe UI", 13));
        return label;
    }

    private void styleButton(Button btn, String color) {
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold; -fx-cursor: hand;");
    }
}