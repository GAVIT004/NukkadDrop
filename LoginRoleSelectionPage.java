package com.prabhat.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class LoginRoleSelectionPage extends Application {

    public static String selectedRole;  // This can be used to pass role to other classes

    private Scene selectScene;
    private Stage primaryStage;

    public Parent createScene(Stage stage) {
        this.primaryStage = stage;

        // Background image setup
        Image backgroundImage = new Image("Assets/image/bussinessowner.jpg");
        BackgroundImage bgImage = new BackgroundImage(backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1600, 1000, true, true, true, true));

        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.setBackground(new Background(bgImage));

        // Title
        Label titleLabel = new Label("Welcome to NukkadDrop");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 36));
        titleLabel.setTextFill(Color.web("#ffffff"));

        Label subtitle = new Label("Select Your Role");
        subtitle.setFont(Font.font("Segoe UI", FontWeight.MEDIUM, 18));
        subtitle.setTextFill(Color.LIGHTGRAY);

        ToggleGroup roleGroup = new ToggleGroup();

        RadioButton boRadio = new RadioButton("BusinessOwner");
        RadioButton skRadio = new RadioButton("Shopkeeper");
        RadioButton dpRadio = new RadioButton("DeliveryPartner");

        boRadio.setToggleGroup(roleGroup);
        skRadio.setToggleGroup(roleGroup);
        dpRadio.setToggleGroup(roleGroup);

        // Style the radio buttons
        for (RadioButton rb : new RadioButton[]{boRadio, skRadio, dpRadio}) {
            rb.setFont(Font.font("Segoe UI", 16));
            rb.setTextFill(Color.WHITE);
        }

        Button submitBtn = new Button("Submit");
        submitBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        submitBtn.setStyle("""
            -fx-background-color: #1a1a33;
            -fx-text-fill: white;
            -fx-background-radius: 10;
            -fx-padding: 10 20;
        """);

        submitBtn.setOnMouseEntered(e -> submitBtn.setStyle("""
            -fx-background-color: #33334d;
            -fx-text-fill: white;
            -fx-background-radius: 10;
            -fx-padding: 10 20;
        """));

        submitBtn.setOnMouseExited(e -> submitBtn.setStyle("""
            -fx-background-color: #1a1a33;
            -fx-text-fill: white;
            -fx-background-radius: 10;
            -fx-padding: 10 20;
        """));

        Label statusLabel = new Label();
        statusLabel.setFont(Font.font("Segoe UI", 14));
        statusLabel.setTextFill(Color.ORANGERED);

        submitBtn.setOnAction(e -> {
            RadioButton selectedRadio = (RadioButton) roleGroup.getSelectedToggle();

            if (selectedRadio == null) {
                statusLabel.setText("Please select a role.");
                return;
            }

            selectedRole = selectedRadio.getText();

            // Navigate to welcomePage
            welcomePage welcome = new welcomePage();
            Scene welcomeScene = new Scene(welcome.createScene(stage), 1550, 800);
            stage.setScene(welcomeScene);
        });

        root.getChildren().addAll(titleLabel, subtitle, boRadio, skRadio, dpRadio, submitBtn, statusLabel);

        return root;
    }

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        Parent content = createScene(stage);
        selectScene = new Scene(content, 1550, 800);
        stage.setTitle("Select Role");
        stage.setScene(selectScene);
        stage.show();
    }

    public static void main(String[] args) {
        Application.launch(args);
    }
}
