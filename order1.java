package com.prabhat.view;

import com.prabhat.controller.shocontroller;
import com.prabhat.model.shopmodel;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class order1 extends Application  {

    Stage primaryStage;
    Scene primaryScene;

    private shopmodel shopModel=new shopmodel();
    private shocontroller Shocontroller=new shocontroller();
    
    public StackPane createOrderPage(Stage stage) {
        // === Root split background layout ===
        HBox splitBackground = new HBox();
        splitBackground.setPrefSize(800, 500);

        // Left background (Dark Blue)
        Pane leftPane = new Pane();
        leftPane.setStyle("-fx-background-color: #0D47A1;");
        leftPane.prefWidthProperty().bind(splitBackground.widthProperty().divide(2));

        // Right background (Off White)
        Pane rightPane = new Pane();
        rightPane.setStyle("-fx-background-color: #FDFDFD;");
        rightPane.prefWidthProperty().bind(splitBackground.widthProperty().divide(2));

        splitBackground.getChildren().addAll(leftPane, rightPane);

        // === Central form layout ===
        BorderPane content = new BorderPane();

        // === Title with split color ===
        Label placeLabel = new Label("Place ");
        placeLabel.setFont(Font.font("Arial", 32));
        placeLabel.setTextFill(Color.WHITE);

        Label orderLabel = new Label("Order");
        orderLabel.setFont(Font.font("Arial", 32));
        orderLabel.setTextFill(Color.web("#0D47A1"));

        HBox titleBox = new HBox(placeLabel, orderLabel);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setSpacing(5);
        BorderPane.setAlignment(titleBox, Pos.CENTER);
        BorderPane.setMargin(titleBox, new Insets(25));
        content.setTop(titleBox);

        // === Center Form ===
        VBox formBox = new VBox(25);
        formBox.setAlignment(Pos.CENTER);
        formBox.setPadding(new Insets(40));
        formBox.setMaxWidth(400);
        formBox.setStyle(
                "-fx-background-color: white; -fx-background-radius: 15px; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0.2, 0, 3);");

        Label label = new Label("ShopName");
        label.setFont(Font.font("Arial", 18));
        label.setTextFill(Color.web("#0D47A1"));

        TextField shopnamefield = new TextField();
        shopnamefield.setPromptText("enter shop name here...");
        shopnamefield.setPrefHeight(40);
        shopnamefield.setStyle("-fx-font-size: 14px; -fx-background-radius: 8px;");

        VBox box1 = new VBox(5, label, shopnamefield);
        box1.setAlignment(Pos.CENTER_LEFT);

        Label label2 = new Label("Location");
        label.setFont(Font.font("Arial", 18));
        label.setTextFill(Color.web("#0D47A1"));

        TextField shoplocationfield = new TextField();
        shoplocationfield.setPromptText("enter location here....");
        shoplocationfield.setPrefHeight(40);
        shoplocationfield.setStyle("-fx-font-size: 14px; -fx-background-radius: 8px;");

        VBox box2 = new VBox(5, label2, shoplocationfield);
        box2.setAlignment(Pos.CENTER_LEFT);

        Label label3 = new Label("Phoneno");
        label.setFont(Font.font("Arial", 18));
        label.setTextFill(Color.web("#0D47A1"));

        TextField phonefield = new TextField();
        phonefield.setPromptText("enter phone no....");
        phonefield.setPrefHeight(40);
        phonefield.setStyle("-fx-font-size: 14px; -fx-background-radius: 8px;");

        VBox box3 = new VBox(5, label3, phonefield);
        box2.setAlignment(Pos.CENTER_LEFT);

        formBox.getChildren().addAll(box1,box2,box3);

        StackPane centerPane = new StackPane(formBox);
        centerPane.setPadding(new Insets(10));
        content.setCenter(centerPane);

        // === Bottom Buttons Box (Order + Back) ===
        VBox buttonBox = new VBox(15);
        buttonBox.setAlignment(Pos.CENTER);

        Button orderButton = new Button("✅ Place Order");
        orderButton.setStyle(
                "-fx-background-color: #0D47A1; -fx-text-fill: white; -fx-font-size: 16px; -fx-background-radius: 25px; -fx-padding: 10 25 10 25; -fx-border-color:black; -fx-border-width:2px; -fx-border-radius:10px; -fx-background-radius:10px");
        orderButton.setOnAction(e -> {
            shopModel.setShopName(shopnamefield.getText());
            shopModel.setLocation(shoplocationfield.getText());
            shopModel.setPhoneno(phonefield.getText());

            Shocontroller.adduserrequest(shopModel);

            OrderPlacedPage.show(stage); // ✅ Navigate to the OrderPlacedPage
        });

        Button backButton = new Button("Back");
        backButton.setStyle(
                "-fx-background-color: #0D47A1; -fx-text-fill: white; -fx-font-size: 16px; -fx-background-radius: 25px; -fx-padding: 10 25 10 25; -fx-border-color:black; -fx-border-width:2px; -fx-border-radius:10px; -fx-background-radius:10px");

        backButton.setOnAction(e -> homepage.show(stage)); // ✅ Back to homepage
    

        buttonBox.getChildren().addAll(orderButton, backButton);
        BorderPane.setAlignment(buttonBox, Pos.CENTER);
        BorderPane.setMargin(buttonBox, new Insets(10, 0, 25, 0));
        content.setBottom(buttonBox);

        // === Stack full layout ===
        StackPane root = new StackPane();
        root.getChildren().addAll(splitBackground, content);

        return root;
    }

    // private VBox createField(String labelText, String promptText) {
    //     Label label = new Label(labelText);
    //     label.setFont(Font.font("Arial", 18));
    //     label.setTextFill(Color.web("#0D47A1"));

    //     TextField field = new TextField();
    //     field.setPromptText(promptText);
    //     field.setPrefHeight(40);
    //     field.setStyle("-fx-font-size: 14px; -fx-background-radius: 8px;");

    //     VBox box = new VBox(5, label, field);
    //     box.setAlignment(Pos.CENTER_LEFT);
    //     return box;
    // }

    @Override
    public void start(Stage stage) throws Exception {
        order1 orderPage = new order1();
        StackPane root = orderPage.createOrderPage(stage);
        Scene scene = new Scene(root, 1550, 850);
        primaryStage = stage;
        primaryScene = scene;
        stage.setScene(scene);
        stage.setTitle("Order Page - NukkadDrop");
        stage.show();
    }


    

    }