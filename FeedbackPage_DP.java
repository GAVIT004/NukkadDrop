package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class FeedbackPage_DP {

    public VBox getContent() {
        VBox outer = new VBox();
        outer.setStyle("-fx-background-color: #a4c9e7;");
        outer.setAlignment(Pos.CENTER);
        outer.setPadding(new Insets(40));

        VBox card = new VBox(20);
        card.setPadding(new Insets(30));
        card.setAlignment(Pos.TOP_CENTER);
        card.setStyle(
                "-fx-background-color: #dfeefa;" +
                "-fx-background-radius: 16;" +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 5);"
        );

        Label header = new Label("We value your opinion.");
        header.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        header.setTextFill(Color.web("#1a1a1a"));

        Label ratingPrompt = new Label("How would you rate your overall experience?");
        ratingPrompt.setFont(Font.font("Segoe UI", 14));
        ratingPrompt.setTextFill(Color.web("#333"));

        HBox starsBox = new HBox(10);
        starsBox.setAlignment(Pos.CENTER);

        ToggleGroup starGroup = new ToggleGroup();
        RadioButton[] stars = new RadioButton[5];
        for (int i = 0; i < 5; i++) {
            RadioButton star = new RadioButton("★");
            star.setFont(Font.font("Segoe UI", 24));
            star.setStyle("-fx-text-fill: #ccc;");
            star.setToggleGroup(starGroup);

            int index = i;
            star.setOnAction(e -> {
                for (int j = 0; j < 5; j++) {
                    stars[j].setStyle(j <= index ?
                            "-fx-text-fill: gold; -fx-background-color: transparent;" :
                            "-fx-text-fill: #ccc; -fx-background-color: transparent;");
                }
            });

            stars[i] = star;
            starsBox.getChildren().add(star);
        }

        Label commentPrompt = new Label("Kindly take a moment to tell us what you think.");
        commentPrompt.setFont(Font.font("Segoe UI", 14));
        commentPrompt.setTextFill(Color.web("#333"));

        TextArea commentBox = new TextArea();
        commentBox.setPromptText("Write your experience here...");
        commentBox.setPrefRowCount(4);
        commentBox.setWrapText(true);
        commentBox.setMaxWidth(400);
        commentBox.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");

        Button submitBtn = new Button("Share my feedback");
        submitBtn.setStyle(
                "-fx-background-color: #2c509d;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 25;"
        );

        submitBtn.setOnAction(e -> {
            RadioButton selectedStar = (RadioButton) starGroup.getSelectedToggle();
            String rating = selectedStar != null ? selectedStar.getText() : "No Rating";
            String comment = commentBox.getText().trim();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Feedback Received");
            alert.setHeaderText("Thank you for your feedback!");
            alert.setContentText("Rating: " + rating + "\nComment: " + comment);
            alert.showAndWait();

            starGroup.selectToggle(null);
            for (RadioButton star : stars) {
                star.setStyle("-fx-text-fill: #ccc; -fx-background-color: transparent;");
            }
            commentBox.clear();
        });

        card.getChildren().addAll(header, ratingPrompt, starsBox, commentPrompt, commentBox, submitBtn);
        outer.getChildren().add(card);
        return outer;
    }
}
