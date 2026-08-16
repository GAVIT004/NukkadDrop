package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class SidebarContainer {

    public static BorderPane wrapWithSidebar(Stage stage, Parent centerContent, String activeItem) {
        BorderPane layout = new BorderPane();
        layout.setStyle("-fx-background-color: #f5f7fa;");

        // 1. LEFT SIDEBAR BUILDER
        VBox sidebar = new VBox(10);
        sidebar.setPrefWidth(250);
        sidebar.setPadding(new Insets(20, 15, 20, 15));
        sidebar.setStyle("-fx-background-color: #ffffff; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 15, 0, 2, 0);");

        Text brandLogo = new Text("NukkadDrop.");
        brandLogo.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 24));
        brandLogo.setFill(Color.web("#3498db"));
        VBox.setMargin(brandLogo, new Insets(0, 0, 30, 10));

        // ✅ REMOVED: dashboardBtn and driversBtn declarations entirely
        Button allProductsBtn = createBtn("🌐", "All Products", activeItem.equalsIgnoreCase("All Products"));
        Button myProductsBtn = createBtn("📦", "My Products", activeItem.equalsIgnoreCase("My Products"));
        Button addProductBtn = createBtn("➕", "Add Product", activeItem.equalsIgnoreCase("Add Product"));
        Button orderRequestsBtn = createBtn("🔔", "Order Requests", activeItem.equalsIgnoreCase("Order Requests"));
        Button analyticsBtn = createBtn("📈", "Analytics", activeItem.equalsIgnoreCase("Analytics"));
        
        Region sideSpacer = new Region();
        VBox.setVgrow(sideSpacer, Priority.ALWAYS);
        
        Button settingsBtn = createBtn("⚙", "Settings/Plans", activeItem.equalsIgnoreCase("Settings/Plans"));
        Button contactBtn = createBtn("💬", "Contact Support", activeItem.equalsIgnoreCase("Contact Support"));

        // Routing engine mapping
        allProductsBtn.setOnAction(e -> navigate(stage, new ProductInventoryPage().createScene(stage)));
        myProductsBtn.setOnAction(e -> navigate(stage, new MyProductsPage().createScene(stage)));
        addProductBtn.setOnAction(e -> navigate(stage, new addProduct().createScene(stage)));
        orderRequestsBtn.setOnAction(e -> navigate(stage, new notification_bo().createScene(stage))); 
        analyticsBtn.setOnAction(e -> navigate(stage, new analyticsPage_bo().createScene(stage)));
        contactBtn.setOnAction(e -> navigate(stage, new chatbotPage().createScene(stage)));
        
        settingsBtn.setOnAction(e -> {
            planPage plan = new planPage();
            navigate(stage, plan.createScene(
                () -> navigate(stage, new paymentpage().createPaymentScene(stage, () -> {}, () -> {})), 
                () -> navigate(stage, new ProductInventoryPage().createScene(stage)) // Fallback to inventory page safely
            ));
        });

        // ✅ REMOVED: Dashboard and Drivers buttons from children aggregation list
        sidebar.getChildren().addAll(
            brandLogo, allProductsBtn, myProductsBtn, addProductBtn, 
            orderRequestsBtn, analyticsBtn, sideSpacer, settingsBtn, contactBtn
        );

        layout.setLeft(sidebar);
        layout.setCenter(centerContent);

        return layout;
    }

    private static Button createBtn(String icon, String text, boolean isActive) {
        Button btn = new Button(icon + "   " + text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 15));
        
        if (isActive) {
            btn.setStyle("-fx-background-color: #ebf5fb; -fx-text-fill: #3498db; -fx-background-radius: 10; -fx-padding: 12 15; -fx-cursor: hand;");
        } else {
            btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #64748b; -fx-background-radius: 10; -fx-padding: 12 15; -fx-cursor: hand;");
            btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #3498db; -fx-background-radius: 10; -fx-padding: 12 15; -fx-cursor: hand;"));
            btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #64748b; -fx-background-radius: 10; -fx-padding: 12 15; -fx-cursor: hand;"));
        }
        return btn;
    }

    private static void navigate(Stage stage, Parent root) {
        if (stage != null && stage.getScene() != null) {
            stage.getScene().setRoot(root);
        } else if (stage != null) {
            Scene scene = new Scene(root, 1050, 650); 
            stage.setScene(scene);
        }
    }
}