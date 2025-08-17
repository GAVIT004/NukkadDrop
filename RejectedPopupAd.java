package com.prabhat.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class RejectedPopupAd {
    public static void show(String partnerName) {
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("Partner Rejected");

        Label label = new Label("❌ " + partnerName + " has been rejected successfully!");
        label.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Button okBtn = new Button("OK");
        okBtn.setStyle("-fx-background-color: #E53935; -fx-text-fill: white; -fx-font-size: 14px;");
        okBtn.setOnAction(e -> popupStage.close());

        VBox layout = new VBox(20, label, okBtn);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding: 30; -fx-background-color: #FDECEA; -fx-background-radius: 10;");

        popupStage.setScene(new Scene(layout));
        popupStage.showAndWait();
    }
}
