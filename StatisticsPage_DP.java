package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.*;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class StatisticsPage_DP {

    public VBox getContent() {
        VBox fullContent = new VBox();
        fullContent.setAlignment(Pos.TOP_CENTER);

        // Main VBox (scrollable content)
        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #68aae4ff;");

        Label title = new Label("📊 Delivery Statistics");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 26));
        title.setTextFill(Color.web("#198754"));

        HBox chartsBox = new HBox(30, createBarChart(), createPieChart());
        chartsBox.setAlignment(Pos.CENTER);

        // Add only charts and title (no delivery history section)
        root.getChildren().addAll(title, chartsBox);

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.setPadding(new Insets(10));

        fullContent.getChildren().add(scrollPane);
        return fullContent;
    }

    private BarChart<String, Number> createBarChart() {
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Month");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Deliveries");

        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("📅 Monthly Deliveries");
        barChart.setLegendVisible(false);
        barChart.setPrefSize(400, 300);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.getData().add(new XYChart.Data<>("Jan", 30));
        series.getData().add(new XYChart.Data<>("Feb", 45));
        series.getData().add(new XYChart.Data<>("Mar", 38));
        series.getData().add(new XYChart.Data<>("Apr", 55));
        series.getData().add(new XYChart.Data<>("May", 42));

        barChart.getData().add(series);
        return barChart;
    }

    private PieChart createPieChart() {
        PieChart pieChart = new PieChart();
        pieChart.setTitle("📈 Delivery Completion Status");
        pieChart.setPrefSize(400, 300);

        pieChart.getData().add(new PieChart.Data("Completed", 320));
        pieChart.getData().add(new PieChart.Data("Pending", 50));
        pieChart.getData().add(new PieChart.Data("Failed", 14));

        return pieChart;
    }
}
