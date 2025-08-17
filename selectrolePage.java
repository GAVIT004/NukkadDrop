package com.prabhat.view;

import javafx.animation.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class selectrolePage extends Application {

    public static String selectedRole;
    private Stage primaryStage;
    private welcomePage welcomePage;


    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.welcomePage = new welcomePage();
        initializeUI();
    }

    private void initializeUI() {
        // NavBar
        HBox navBar = new HBox();
        navBar.setPadding(new Insets(25, 45, 25, 45));
        navBar.setStyle("-fx-background-color: linear-gradient(to right, #16222A, #3A6073);");
        navBar.setAlignment(Pos.CENTER_LEFT);

        Text logo = new Text("NukkadDrop");
        logo.setFill(Color.WHITE);
        logo.setFont(Font.font("Arial Bold", 30));
        navBar.getChildren().add(logo);

        // Animated Welcome text
        Text welcomeText = new Text("Welcome to NukkadDrop");
        welcomeText.setFont(Font.font("Arial Black", 44));
        welcomeText.setFill(Color.BLUE);
        welcomeText.setEffect(new DropShadow(25, Color.BLUE));
        VBox.setMargin(welcomeText, new Insets(40, 0, 10, 0));
        welcomeText.setStyle("-fx-letter-spacing: 2px;");
        welcomeText.setOpacity(0);

        // Fade in animation for welcome text
        FadeTransition welcomeFade = new FadeTransition(Duration.seconds(2.2), welcomeText);
        welcomeFade.setFromValue(0);
        welcomeFade.setToValue(1);
        welcomeFade.play();

        // Select Role text
        Text selectRole = new Text("Select Role");
        selectRole.setFont(Font.font("Arial", 36));
        selectRole.setFill(Color.web("#ff1414ff"));
        selectRole.setStyle("-fx-font-weight: bold; -fx-letter-spacing: 2px;");
        VBox.setMargin(selectRole, new Insets(20, 0, 18, 0));

        // Role Buttons
        HBox buttonBox = new HBox(50);
        buttonBox.setAlignment(Pos.CENTER);

        Button ownerButton = createRoleButton("Business_Owner", "Assets/image/bussinessowner.jpg", "#2196F3");
        Button shopkeeperButton = createRoleButton("Shopkeeper", "Assets/image/shopkeeper.jpg", "#9C27B0");
        Button deliveryButton = createRoleButton("Delivery_Partner", "Assets/image/delevarypart.jpg", "#ff006fff");

        buttonBox.getChildren().addAll(ownerButton, shopkeeperButton, deliveryButton);

        // Floating Animations for buttons
        addFloatingAnimation(ownerButton, 0.0);
        addFloatingAnimation(shopkeeperButton, 0.8);
        addFloatingAnimation(deliveryButton, 1.5);

        // Navigation on click
        ownerButton.setOnAction(e -> selectRoleAndNavigate("Business_Owner"));
        shopkeeperButton.setOnAction(e -> selectRoleAndNavigate("Shopkeeper"));
        deliveryButton.setOnAction(e -> selectRoleAndNavigate("Delivery_Partner"));
        

        VBox rolesBox = new VBox(selectRole, buttonBox);
        rolesBox.setAlignment(Pos.CENTER);

        // Main layout
        VBox mainLayout = new VBox(navBar, welcomeText, rolesBox);
        mainLayout.setAlignment(Pos.TOP_CENTER);
        mainLayout.setSpacing(25);
        mainLayout.setPadding(new Insets(0, 0, 0, 0));
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom,#0D1F4B 5%,#141E30 100%);");

        Scene scene = new Scene(mainLayout);
        primaryStage.setScene(scene);
        primaryStage.setTitle("NukkadDrop | Select Role");
        primaryStage.setMaximized(true);
        primaryStage.setFullScreen(true);
        primaryStage.show();
    }

    private Button createRoleButton(String label, String imagePath, String color) {
        ImageView imgView = new ImageView(new Image(imagePath));
        imgView.setFitHeight(105);
        imgView.setFitWidth(105);

        Button btn = new Button(label, imgView);
        btn.setFont(Font.font("Arial", 21));
        btn.setTextFill(Color.WHITE);
        btn.setStyle(
                "-fx-background-color: " + color + "; " +
                "-fx-background-radius: 25px; " +
                "-fx-padding: 18px 38px;" +
                "-fx-graphic-text-gap: 17px;" +
                "-fx-font-weight: bold;" +
                "-fx-effect: dropshadow(gaussian, rgba(44,44,44,0.29), 14, 0, 0, 6);"
        );
        addHoverEffect(btn, color);
        btn.setPrefWidth(270);
        return btn;
    }

    private void addHoverEffect(Button btn, String baseColor) {
        DropShadow shadow = new DropShadow(32, Color.web(baseColor).darker().deriveColor(0,1,1,0.58));
        btn.setOnMouseEntered(e -> {
            btn.setScaleX(1.07);
            btn.setScaleY(1.07);
            btn.setEffect(shadow);
            btn.setStyle(btn.getStyle() +
                    "-fx-background-color: derive(" + baseColor + ", 35%); " +
                    "-fx-cursor: hand; " +
                    "-fx-border-width: 0 0 6 0; -fx-border-color: gold; "
            );
        });
        btn.setOnMouseExited(e -> {
            btn.setScaleX(1.0);
            btn.setScaleY(1.0);
            btn.setEffect(null);
            btn.setStyle(btn.getStyle().replaceAll("-fx-border-width: 0 0 6 0; -fx-border-color: gold; ", ""));
        });
    }

    private void addFloatingAnimation(Button btn, double startOffset) {
        TranslateTransition tt = new TranslateTransition(Duration.seconds(2.5), btn);
        tt.setFromY(0);
        tt.setToY(-35);
        tt.setDelay(Duration.seconds(startOffset));
        tt.setCycleCount(Animation.INDEFINITE);
        tt.setAutoReverse(true);
        tt.play();
    }

    private void selectRoleAndNavigate(String role) {
        selectedRole = role;
        welcomePage.setSelectionRole(role);
        welcomePage.start(primaryStage);
    }

    // public static void main(String[] args) {
    //     launch(args);
    // }
}