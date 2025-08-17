// ✅ AssignedDeliveriesPage.java
package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import java.util.ArrayList;
import java.util.List;

import com.prabhat.view.map.LocationFormApp;

public class AssignedDeliveriesPage_DP {

    private static final List<DeliveryModel_DP> newDeliveries = new ArrayList<>();
    private static final List<DeliveryModel_DP> activeDeliveries = new ArrayList<>();

    static {
        newDeliveries.add(new DeliveryModel_DP("ND001", "18.5195", "73.8553", "18.5260", "73.8740"));
        newDeliveries.add(new DeliveryModel_DP("ND002", "18.5120", "73.8500", "18.5255", "73.8700"));
    }

    public VBox getContent() {
        VBox main = new VBox(20);
        main.setPadding(new Insets(20));

        Label heading = new Label("📦 Assigned Deliveries");
        heading.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));

        TabPane tabPane = new TabPane();
        tabPane.setStyle("-fx-tab-min-width: 200px; -fx-tab-max-width: 200px; -fx-tab-height: 45px; -fx-background-color: #e3f2fd; -fx-border-color: #90caf9; -fx-border-radius: 10; -fx-background-radius: 10; -fx-padding: 5; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 8, 0, 0, 1);");
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        Tab newTab = new Tab("📥 New Deliveries");
        VBox newSection = new VBox(15);
        newSection.setPadding(new Insets(20));
        newSection.setStyle("-fx-background-color: #ffffff; -fx-border-radius: 15; -fx-background-radius: 15; -fx-border-color: #90caf9; -fx-border-width: 1.5; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 8, 0, 0, 1);");
        for (DeliveryModel_DP delivery : newDeliveries) {
            newSection.getChildren().add(createDeliveryCard(delivery, true));
        }
        newTab.setContent(newSection);

        Tab activeTab = new Tab("🚚 Active Deliveries");
        VBox activeSection = new VBox(15);
        activeSection.setPadding(new Insets(20));
        activeSection.setStyle("-fx-background-color: #ffffff; -fx-border-radius: 15; -fx-background-radius: 15; -fx-border-color: #c5e1a5; -fx-border-width: 1.5; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 8, 0, 0, 1);");
        for (DeliveryModel_DP delivery : activeDeliveries) {
            activeSection.getChildren().add(createDeliveryCard(delivery, false));
        }
        activeTab.setContent(activeSection);

        tabPane.getTabs().addAll(newTab, activeTab);

        VBox tabBox = new VBox(tabPane);
        tabBox.setStyle("-fx-background-color: linear-gradient(to right, #e3f2fd, #ffffff); -fx-border-color: #90caf9; -fx-border-width: 0 0 2 0; -fx-padding: 10; -fx-background-radius: 10;");

        main.getChildren().addAll(heading, tabBox);
        return main;
    }

    private HBox createDeliveryCard(DeliveryModel_DP delivery, boolean isNew) {
        HBox card = new HBox(15);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(15));
        card.setStyle("-fx-background-color: #fafafa; -fx-border-color: #dce3ea; -fx-border-width: 1.2; -fx-background-radius: 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.06), 6, 0, 0, 2);");

        VBox info = new VBox(6);

        Label idLabel = new Label("📄 Delivery ID: " + delivery.getDeliveryId());
        idLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));

        Label statusLabel = new Label("Status: " + delivery.getStatus());
        statusLabel.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 13));
        statusLabel.setTextFill(Color.GRAY);

        Label pickup = new Label("📍 Pickup: (" + delivery.getPickupLat() + ", " + delivery.getPickupLng() + ")");
        pickup.setFont(Font.font("Segoe UI", 13));

        Label drop = new Label("📦 Drop: (" + delivery.getDropLat() + ", " + delivery.getDropLng() + ")");
        drop.setFont(Font.font("Segoe UI", 13));

        Label type = new Label("🚚 Type: Standard Delivery");
        type.setFont(Font.font("Segoe UI", 13));

        info.getChildren().addAll(idLabel, statusLabel, pickup, drop, type);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button actionBtn = new Button(isNew ? "Accept" : "View Map");
        actionBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
        actionBtn.setStyle("-fx-background-color: linear-gradient(to right, #2c7be5, #1a66cc); -fx-text-fill: white; -fx-background-radius: 20; -fx-padding: 8 20;");

        actionBtn.setOnAction(e -> {
        
            if (isNew) {
                delivery.setStatus("Ongoing");
                newDeliveries.remove(delivery);
                activeDeliveries.add(delivery);
            }
            DeliveryMapPage_DP mapPage = new DeliveryMapPage_DP(
                    delivery.getPickupLat(),
                    delivery.getPickupLng(),
                    delivery.getDropLat(),
                    delivery.getDropLng()
            );

            LocationFormApp locationFormApp = new LocationFormApp();
            WelcomePage_DP.loadPage(locationFormApp.getContent());
        });

        card.getChildren().addAll(info, spacer, actionBtn);
        return card;
    }
}
