package com.prabhat.view;

import java.util.List;

import com.prabhat.controller.shocontroller; // Ensure this is imported
import com.prabhat.model.OrderData;
import com.prabhat.model.shopmodel;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ShopkeeperInfoPageAd {

    public Parent createScene(Stage stage, shopmodel sk) {
        Label title = new Label("Shopkeeper Details");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));

        // Info Section
        ImageView userIcon = new ImageView(new Image("https://cdn-icons-png.flaticon.com/128/3135/3135715.png", 70, 70, true, true));
        VBox iconBox = new VBox(userIcon);
        iconBox.setPadding(new Insets(10, 20, 10, 10));

        Label nameLabel = new Label("Name: " + sk.getOwnerName());
        Label contactLabel = new Label("Contact: " + sk.getPhoneno());
        Label emailLabel = new Label("Email: " + sk.getEmail());
        VBox detailsBox = new VBox(10, nameLabel, contactLabel, emailLabel);

        Label shopLabel = new Label("Shop Name: " + sk.getShopName());
        Label addressLabel = new Label("Address: " + sk.getAddress());
        VBox shopBox = new VBox(10, shopLabel, addressLabel);
        shopBox.setPadding(new Insets(0, 0, 0, 50));

        HBox infoSection = new HBox(20, iconBox, detailsBox, shopBox);
        infoSection.setPadding(new Insets(20));
        infoSection.setStyle("-fx-background-color: #E3F2FD; -fx-border-color: #90CAF9; -fx-border-radius: 8;");
        infoSection.setAlignment(Pos.CENTER_LEFT);

        // Order History Table
        TableView<String[]> orderTable = new TableView<>();
        orderTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        
        TableColumn<String[], String> col1 = new TableColumn<>("Product");
        col1.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue()[0]));
        TableColumn<String[], String> col2 = new TableColumn<>("Date");
        col2.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue()[1]));
        TableColumn<String[], String> col3 = new TableColumn<>("Total");
        col3.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue()[2]));
        TableColumn<String[], String> col4 = new TableColumn<>("Status");
        col4.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue()[5]));
        orderTable.getColumns().add(col1);
        orderTable.getColumns().add(col2);
        orderTable.getColumns().add(col3);
        orderTable.getColumns().add(col4);

        // Fetch live orders from Controller
        List<OrderData> orders = new shocontroller().getOrdersByShopkeeper(sk.getEmail());
if (orders != null) {
    for (OrderData order : orders) {
        orderTable.getItems().add(new String[] {
            order.getItems() != null ? order.getItems().toString() : "N/A", // Use items field
            order.getDate(),
            "₹" + order.getTotalAmount(), // Use the method name from your DAO
            "N/A", // Rating doesn't exist in OrderData
            "N/A", // Feedback doesn't exist in OrderData
            order.getStatus()
        });
    }
}

        Button backBtn = new Button("← Back to List");
        styleButton(backBtn, "#0D47A1");
        backBtn.setOnAction(e -> stage.getScene().setRoot(new ShopkeeperAd().createScene(stage)));

        VBox content = new VBox(20, title, infoSection, orderTable, backBtn);
        content.setPadding(new Insets(30));
        content.setStyle("-fx-background-color: #FAFAFA;");
        
        return new ScrollPane(content) {{ setFitToWidth(true); }};
    }

    private static void styleButton(Button button, String color) {
        button.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold;");
    }
}