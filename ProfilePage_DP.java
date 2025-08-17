package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class ProfilePage_DP {

    public VBox getContent() {
        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));

        Label title = new Label("👤 Profile");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        title.setTextFill(Color.web("#198754"));

        Label name = new Label("Name: Prasad Chede");
        name.setFont(Font.font("Segoe UI", 16));

        Label mobile = new Label("Mobile: +91-9876543210");
        mobile.setFont(Font.font("Segoe UI", 16));

        Label email = new Label("Email: prasad@nukkaddrop.com");
        email.setFont(Font.font("Segoe UI", 16));

        layout.getChildren().addAll(title, name, mobile, email);
        return layout;
    }
}
