package com.prabhat.view;

import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import javafx.application.Platform;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;
import javafx.stage.Stage;

import java.util.*;

public class analyticsPage_bo {

    private Stage mainStage;
    private VBox profilePopup;
    private boolean isProfileVisible = false;

    private Label totalProductsLabel = new Label("0");
    private Label totalOrdersLabel = new Label("0");
    private Label totalRevenueLabel = new Label("₹0");
    private VBox chartContainer = new VBox();

    public Parent createScene(Stage primaryStage) {
        this.mainStage = primaryStage;

        // 1. Root container
        StackPane rootStack = new StackPane();
        rootStack.setStyle("-fx-background-color: #f5f7fa;");

        // --- IMPROVED WHITE TOP BAR ---
        HBox topBar = new HBox(20);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(20, 40, 20, 40));
        // THIS STYLE CREATES THE WHITE BAR LOOK:
        topBar.setStyle("-fx-background-color: white; -fx-border-color: #e2e8f0; -fx-border-width: 0 0 1 0;");
        
        Text pageTitle = new Text("Analytics Dashboard");
        pageTitle.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        Button notifBtn = new Button("🔔");
        notifBtn.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 50%; -fx-pref-width: 40; -fx-pref-height: 40;");
        
        Button profileBtn = new Button("👤");
        profileBtn.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 50%; -fx-pref-width: 40; -fx-pref-height: 40;");
        profileBtn.setOnAction(e -> toggleProfilePopup());
        
        topBar.getChildren().addAll(pageTitle, spacer, notifBtn, profileBtn);

        // 2. Main Content
        VBox mainContent = new VBox(25);
        mainContent.setPadding(new Insets(30, 40, 40, 40));
        mainContent.setMaxWidth(1200);

        HBox kpiRow = new HBox(20);
        kpiRow.getChildren().addAll(
            createKpiCard("Total Products", totalProductsLabel, "📦"),
            createKpiCard("Total Orders", totalOrdersLabel, "🛒"),
            createKpiCard("Total Revenue", totalRevenueLabel, "💰")
        );

        // Chart Card container
        VBox lineChartCard = createChartCard("Revenue Trend", chartContainer);
        HBox.setHgrow(lineChartCard, Priority.ALWAYS);

        mainContent.getChildren().addAll(kpiRow, lineChartCard);

        // 3. Layout Wrapper
        VBox fullView = new VBox(topBar, mainContent);
        BorderPane unifiedFramework = SidebarContainer.wrapWithSidebar(mainStage, fullView, "Analytics");

        // 4. Profile Popup Setup
        profilePopup = ProfilePopupFactory.buildProfilePopup(mainStage, new ArrayList<>());
        
        // 5. Overlay Setup
        StackPane overlayStack = new StackPane(unifiedFramework, profilePopup);
        rootStack.getChildren().add(overlayStack);

        loadDashboardData();
        return rootStack;
    }

    private void loadDashboardData() {
        new Thread(() -> {
            try {
                Firestore db = FirestoreClient.getFirestore();
                String ownerEmail = welcomePage.userEmail;
                
                QuerySnapshot productQuery = db.collection("Product").whereEqualTo("uploadedBy", ownerEmail).get().get();
                QuerySnapshot orderQuery = db.collection("orders").whereEqualTo("sellerEmail", ownerEmail).get().get();
                
                Map<String, Double> revenueByDate = new TreeMap<>();
                double totalRev = 0;

                for (DocumentSnapshot doc : orderQuery) {
                    String date = doc.getString("date");
                    String rawAmount = doc.getString("totalAmount");
                    double amount = parseRevenue(rawAmount);
                    totalRev += amount;
                    if (date != null) revenueByDate.put(date, revenueByDate.getOrDefault(date, 0.0) + amount);
                }

                final int pCount = productQuery.size();
                final int oCount = orderQuery.size();
                final double finalRev = totalRev;

                Platform.runLater(() -> {
                    totalProductsLabel.setText(String.valueOf(pCount));
                    totalOrdersLabel.setText(String.valueOf(oCount));
                    totalRevenueLabel.setText("₹" + String.format("%,.0f", finalRev));
                    chartContainer.getChildren().clear();
                    chartContainer.getChildren().add(createRevenueLineChart(revenueByDate));
                });
            } catch (Exception e) { e.printStackTrace(); }
        }).start();
    }

    private LineChart<String, Number> createRevenueLineChart(Map<String, Double> data) {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        LineChart<String, Number> chart = new LineChart<>(xAxis, yAxis);
        chart.setAnimated(true);
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Revenue");
        List<String> sortedDates = new ArrayList<>(data.keySet());
        Collections.sort(sortedDates);
        for (String date : sortedDates) series.getData().add(new XYChart.Data<>(date, data.get(date)));
        chart.getData().add(series);
        return chart;
    }

    private double parseRevenue(String input) {
        try { return Double.parseDouble(input.replaceAll("[^0-9.]", "")); } catch (Exception e) { return 0; }
    }

    private VBox createKpiCard(String title, Label val, String icon) {
        val.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        VBox card = new VBox(10, new Text(icon + " " + title), val);
        card.setPrefWidth(250);
        card.setStyle("-fx-background-color: white; -fx-padding: 20; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 5, 0, 0, 2);");
        return card;
    }

    private VBox createChartCard(String title, Region content) {
        VBox card = new VBox(15, new Text(title){{setFont(Font.font("Arial", FontWeight.BOLD, 16));}}, content);
        card.setStyle("-fx-background-color: white; -fx-padding: 20; -fx-background-radius: 12;");
        return card;
    }

    private void toggleProfilePopup() {
        isProfileVisible = !isProfileVisible;
        ProfilePopupFactory.togglePopup(profilePopup, isProfileVisible);
    }
}