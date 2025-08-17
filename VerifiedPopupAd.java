package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class VerifiedPopupAd {

    public static void show(String partnerName) {
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("Partner Verified");

        ImageView successIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/845/845646.png"));
        successIcon.setFitWidth(100);
        successIcon.setFitHeight(100);

        Label message = new Label("Congratulations! Partner Verified Successfully!!");
        message.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        message.setWrapText(true);
        message.setTextFill(Color.web("#2E7D32"));
        message.setAlignment(Pos.CENTER);

        Button okBtn = new Button("OK");
        okBtn.setStyle(
                "-fx-background-color: #2E7D32; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");
        okBtn.setOnMouseEntered(e -> okBtn.setStyle(
                "-fx-background-color: #2E7D32; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0.5, 0, 2);"));
        okBtn.setOnMouseExited(e -> okBtn.setStyle(
                "-fx-background-color: #2E7D32; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;"));
        okBtn.setOnAction(e -> popupStage.close());

        VBox layout = new VBox(20, successIcon, message, okBtn);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));
        layout.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(12), Insets.EMPTY)));
        layout.setEffect(new DropShadow(10, Color.rgb(0, 0, 0, 0.15)));

        Scene scene = new Scene(layout, 1550, 800);
        popupStage.setScene(scene);
        popupStage.setResizable(false);
        popupStage.showAndWait();
    }
}
