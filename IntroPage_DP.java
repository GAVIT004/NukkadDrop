
package com.prabhat.view;

import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class IntroPage_DP extends Application {

    @Override
    public void start(Stage primaryStage) {
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #e6fff3, #cde6ff);");

        VBox centerBox = new VBox(10);
        centerBox.setAlignment(Pos.CENTER);

        Label welcomeText = new Label("Welcome to");
        welcomeText.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 26));
        welcomeText.setTextFill(Color.web("#555"));

        Label logo = new Label("🚚 NUKKAD DROP");
        logo.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 38));
        logo.setTextFill(Color.web("#2c7be5"));

        Label tagline = new Label("Delivering Smiles, One Drop at a Time");
        tagline.setFont(Font.font("Segoe UI", FontWeight.MEDIUM, 18));
        tagline.setTextFill(Color.web("#198754"));

        welcomeText.setOpacity(0);
        logo.setOpacity(0);
        tagline.setOpacity(0);

        centerBox.getChildren().addAll(welcomeText, logo, tagline);
        root.getChildren().add(centerBox);

        Scene scene = new Scene(root, 1550, 800);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Welcome - Nukkad Drop");
        primaryStage.show();

        FadeTransition fadeWelcome = new FadeTransition(Duration.seconds(1.0), welcomeText);
        fadeWelcome.setFromValue(0);
        fadeWelcome.setToValue(1);

        FadeTransition fadeLogo = new FadeTransition(Duration.seconds(1.5), logo);
        fadeLogo.setFromValue(0);
        fadeLogo.setToValue(1);
        fadeLogo.setDelay(Duration.seconds(0.8));

        FadeTransition fadeTagline = new FadeTransition(Duration.seconds(1.5), tagline);
        fadeTagline.setFromValue(0);
        fadeTagline.setToValue(1);
        fadeTagline.setDelay(Duration.seconds(1.6));

        fadeWelcome.play();
        fadeLogo.play();
        fadeTagline.play();

        new Thread(() -> {
            try {
                Thread.sleep(4000);
                javafx.application.Platform.runLater(() -> {
                    try {
                        new WelcomePage_DP().showMain(new Stage());
                        primaryStage.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    public void playIntro(Runnable onFinish) {
    Stage stage = new Stage();
    StackPane root = new StackPane();
    root.setStyle("-fx-background-color: linear-gradient(to bottom right, #e6fff3, #cde6ff);");

    VBox centerBox = new VBox(10);
    centerBox.setAlignment(Pos.CENTER);

    Label welcomeText = new Label("Welcome to");
    welcomeText.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 26));
    welcomeText.setTextFill(Color.web("#555"));

    Label logo = new Label("🚚 NUKKAD DROP");
    logo.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 38));
    logo.setTextFill(Color.web("#2c7be5"));

    Label tagline = new Label("Delivering Smiles, One Drop at a Time");
    tagline.setFont(Font.font("Segoe UI", FontWeight.MEDIUM, 18));
    tagline.setTextFill(Color.web("#198754"));

    welcomeText.setOpacity(0);
    logo.setOpacity(0);
    tagline.setOpacity(0);

    centerBox.getChildren().addAll(welcomeText, logo, tagline);
    root.getChildren().add(centerBox);

    Scene scene = new Scene(root, 1550, 800);
    stage.setScene(scene);
    stage.setTitle("Welcome - Nukkad Drop");
    stage.show();

    FadeTransition fadeWelcome = new FadeTransition(Duration.seconds(1.0), welcomeText);
    fadeWelcome.setFromValue(0);
    fadeWelcome.setToValue(1);

    FadeTransition fadeLogo = new FadeTransition(Duration.seconds(1.5), logo);
    fadeLogo.setFromValue(0);
    fadeLogo.setToValue(1);
    fadeLogo.setDelay(Duration.seconds(0.8));

    FadeTransition fadeTagline = new FadeTransition(Duration.seconds(1.5), tagline);
    fadeTagline.setFromValue(0);
    fadeTagline.setToValue(1);
    fadeTagline.setDelay(Duration.seconds(1.6));

    fadeWelcome.play();
    fadeLogo.play();
    fadeTagline.play();

    new Thread(() -> {
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        javafx.application.Platform.runLater(() -> {
            stage.close();
            onFinish.run();
        });
    }).start();
}

}
