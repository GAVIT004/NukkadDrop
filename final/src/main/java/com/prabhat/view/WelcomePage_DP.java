package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node; // Required
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class WelcomePage_DP {

    private VBox centerContent;
    private static WelcomePage_DP instance;
    
    private static AssignedDeliveriesPage_DP deliveriesPage = new AssignedDeliveriesPage_DP();
    private static ProfilePage_DP profilePage = new ProfilePage_DP();

    public BorderPane showMain(Stage primaryStage) {
        instance = this;
        primaryStage.setTitle("Welcome - Nukkad Drop");

        BorderPane mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: #F8FAFC;");

        // --- SIDEBAR ---
        VBox sidebar = new VBox(15);
        sidebar.setPrefWidth(240);
        sidebar.setPadding(new Insets(20));
        sidebar.setStyle("-fx-background-color: white; -fx-border-color: #E2E8F0; -fx-border-width: 0 1 0 0;");
        
        Label logo = new Label("Nukkad Drop");
        logo.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 20));
        logo.setTextFill(Color.web("#10B981"));
        
        sidebar.getChildren().addAll(logo, new Separator(), 
            createSidebarBtn("📦 Assigned Deliveries", e -> loadPage(deliveriesPage.getContent())),
            new Region() {{ VBox.setVgrow(this, Priority.ALWAYS); }},
            createSidebarBtn("🚪 Logout", e -> handleLogout(primaryStage))
        );

        // --- TOP BAR ---
        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(15, 30, 15, 30));
        topBar.setAlignment(Pos.CENTER_RIGHT);
        topBar.setStyle("-fx-background-color: white; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.03), 10, 0, 0, 2);");
        
        Button notifBtn = new Button("🔔");
        notifBtn.setStyle("-fx-background-color: #F1F5F9; -fx-background-radius: 20; -fx-padding: 5 15; -fx-cursor: hand;");
        
        Button profileBtn = new Button("👤 Profile");
        profileBtn.setStyle("-fx-background-color: #F1F5F9; -fx-background-radius: 20; -fx-padding: 5 15; -fx-cursor: hand;");
        profileBtn.setOnAction(e -> loadPage(profilePage.getContent())); 
        
        topBar.getChildren().addAll(notifBtn, profileBtn);

        // --- CENTER ---
        centerContent = new VBox();
        ScrollPane scrollPane = new ScrollPane(centerContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true); // Ensure it fills height as well
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        
        mainLayout.setLeft(sidebar);
        mainLayout.setTop(topBar);
        mainLayout.setCenter(scrollPane);

        loadPage(deliveriesPage.getContent());
        return mainLayout;
    }

    private Button createSidebarBtn(String text, javafx.event.EventHandler<javafx.event.ActionEvent> handler) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #475569; -fx-font-weight: bold; -fx-padding: 10 15; -fx-cursor: hand;");
        btn.setOnAction(handler);
        return btn;
    }

    private void handleLogout(Stage currentStage) { /* Same as your code */ }

    // UPDATED: Now accepts 'Node' and ensures it expands
    public static void loadPage(Node content) {
        if (instance != null && instance.centerContent != null) {
            // Ensure the content (StackPane or VBox) expands to fill the center area
            if (content instanceof Region) {
                ((Region) content).setMaxWidth(Double.MAX_VALUE);
                ((Region) content).setMaxHeight(Double.MAX_VALUE);
            }
            instance.centerContent.getChildren().setAll(content);
        }
    }
}