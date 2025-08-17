package com.prabhat.view;

import com.prabhat.model.BusinessOwnerDataAd;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class analyticsPage {

    private XYChart.Series<Number, Number> salesSeries;

    public Parent createScene(Stage stage) {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));
        root.setBackground(new Background(new BackgroundFill(Color.web("#e8f0fe"), CornerRadii.EMPTY, Insets.EMPTY)));

        // Title
        Label title = new Label("📈 Business Analytics");
        title.setFont(Font.font("Arial", 28));
        title.setTextFill(Color.web("#1a237e"));
        BorderPane.setAlignment(title, Pos.CENTER);
        root.setTop(title);

        // Setup chart
        NumberAxis xAxis = new NumberAxis();
        xAxis.setLabel("Order Number");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Total Orders");

        LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setTitle("Accepted Orders Over Time");
        lineChart.setLegendVisible(false);
        lineChart.setMinHeight(400);
        lineChart.setAnimated(false);

        salesSeries = new XYChart.Series<>();
        updateChartData();
        lineChart.getData().add(salesSeries);

        VBox content = new VBox(25, lineChart);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));
        root.setCenter(content);

        // Back Button
        Button backButton = new Button("← Back");
        backButton.setFont(Font.font(16));
        backButton.setOnAction(e -> {
            homePage_bo home = new homePage_bo();
            Scene scene = new Scene((Parent) home.createHomePage(stage), 1550, 800);
            stage.setScene(scene);
        });

        HBox bottomBox = new HBox(backButton);
        bottomBox.setAlignment(Pos.CENTER_LEFT);
        bottomBox.setPadding(new Insets(10));
        root.setBottom(bottomBox);

        return root;
    }

    private void updateChartData() {
        salesSeries.getData().clear();
        ObservableList<Integer> acceptedOrders = BusinessOwnerDataAd.getAcceptedOrdersHistory();
        for (int i = 0; i < acceptedOrders.size(); i++) {
            salesSeries.getData().add(new XYChart.Data<>(i + 1, acceptedOrders.get(i)));
        }
    }
}
