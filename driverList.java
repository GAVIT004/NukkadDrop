package com.prabhat.view;

import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.prabhat.dao.delivarydao;
import com.prabhat.model.Deliverypart;

public class driverList {

    private delivarydao deldao = new delivarydao();

    private TableView<Driver> table;
    private TextField searchField;
    private List<Driver> allDrivers = new ArrayList<>();

    public Parent createScene(Stage stage) {
        BorderPane root = new BorderPane();

        // Root background - dark gradient for depth
        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #121417, #1c1f2a);" +
                "-fx-font-family: 'Segoe UI', 'Arial', sans-serif;"
        );

        // Top Title Bar
        HBox titleBar = new HBox();
        titleBar.setAlignment(Pos.CENTER_LEFT);
        titleBar.setPadding(new Insets(20));
        Label titleLabel = new Label("NukkadDrop Dashboard");
        titleLabel.setFont(Font.font("Segoe UI Semibold", 22));
        titleLabel.setTextFill(Color.web("#FAFAFA"));
        titleBar.setStyle("-fx-background-color: #272B3B; -fx-border-color: #3B3F55; -fx-border-width: 0 0 1 0;");
        titleBar.getChildren().add(titleLabel);
        root.setTop(titleBar);

        // Top controls bar: search, title, back button
        HBox topBar = new HBox(12);
        topBar.setPadding(new Insets(12, 20, 12, 20));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: #1F2233; -fx-border-color: #3B3F55; -fx-border-width: 0 0 1 0;");

        // Search field styling
        searchField = new TextField();
        searchField.setPromptText("Search drivers...");
        searchField.setPrefWidth(250);
        searchField.setStyle(
                "-fx-background-color: #2E3147;" +
                "-fx-text-fill: #E1E4EC;" +
                "-fx-prompt-text-fill: #7A809F;" +
                "-fx-background-radius: 8;" +
                "-fx-border-radius: 8;" +
                "-fx-border-color: #555A7B;" +
                "-fx-border-width: 1.5;" +
                "-fx-padding: 8 12 8 12;"
        );
        searchField.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                searchField.setStyle(
                        "-fx-background-color: #2E3147;" +
                        "-fx-text-fill: #E1E4EC;" +
                        "-fx-prompt-text-fill: #7A809F;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-border-color: #8C96FF;" +  // Accent on focus
                        "-fx-border-width: 2;" +
                        "-fx-padding: 8 12 8 12;"
                );
            } else {
                searchField.setStyle(
                        "-fx-background-color: #2E3147;" +
                        "-fx-text-fill: #E1E4EC;" +
                        "-fx-prompt-text-fill: #7A809F;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-border-color: #555A7B;" +
                        "-fx-border-width: 1.5;" +
                        "-fx-padding: 8 12 8 12;"
                );
            }
        });

        // Search button with hover
        Button searchBtn = new Button("Search");
        styleDarkButton(searchBtn, "#2E3147", "#8C96FF", "#6169B8");
        searchBtn.setOnAction(e -> filterTable());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label title = new Label("Driver List ⌄");
        title.setFont(Font.font("Segoe UI Semibold", 16));
        title.setTextFill(Color.web("#CDD6F1"));

        // Back Btn with hover effect
        Button backBtn = new Button("← Back");
        styleDarkButton(backBtn, "#2E3147", "#CDD6F1", "#5A6DC0");
        backBtn.setOnAction(e -> {
            homePage_bo home = new homePage_bo();
            Scene homeScene = new Scene(home.createHomePage(stage), 1550, 800);
            stage.setScene(homeScene);
        });

        topBar.getChildren().addAll(searchField, searchBtn, spacer, title, backBtn);

        // Table - dark styling
        table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        table.setStyle(
                "-fx-background-color: #1A1D2B;" +
                "-fx-control-inner-background: #1A1D2B;" +
                "-fx-table-cell-border-color: transparent;" +
                "-fx-table-header-border-color: transparent;" +
                "-fx-text-background-color: white;"
        );
        table.setPlaceholder(new Label("No drivers found."));
        table.getPlaceholder().setStyle("-fx-text-fill: #7A809F; -fx-font-size: 14;");

        // Table Columns
        TableColumn<Driver, Image> profileCol = new TableColumn<>("Profile");
        profileCol.setPrefWidth(60);
        profileCol.setCellFactory(col -> new TableCell<>() {
            private final ImageView imageView = new ImageView();

            {
                imageView.setFitHeight(36);
                imageView.setFitWidth(36);
                imageView.setClip(new Circle(18, 18, 18));
            }

            @Override
            protected void updateItem(Image image, boolean empty) {
                super.updateItem(image, empty);
                if (empty || image == null) {
                    setGraphic(null);
                } else {
                    imageView.setImage(image);
                    setGraphic(imageView);
                }
            }
        });
        profileCol.setCellValueFactory(new PropertyValueFactory<>("profileImage"));

        TableColumn<Driver, String> nameCol = new TableColumn<>("Name");
        styleTableColumn(nameCol);
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Driver, String> statusCol = new TableColumn<>("Status");
        styleTableColumn(statusCol);
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        TableColumn<Driver, String> deliveryIdCol = new TableColumn<>("Current delivery ID");
        styleTableColumn(deliveryIdCol);
        deliveryIdCol.setCellValueFactory(new PropertyValueFactory<>("deliveryId"));

        TableColumn<Driver, Integer> deliveredCol = new TableColumn<>("Delivered");
        styleTableColumn(deliveredCol);
        deliveredCol.setCellValueFactory(new PropertyValueFactory<>("deliveredCount"));

        TableColumn<Driver, String> vehicleIdCol = new TableColumn<>("Vehicle ID");
        styleTableColumn(vehicleIdCol);
        vehicleIdCol.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));

        TableColumn<Driver, Void> actionsCol = new TableColumn<>("Actions");
        actionsCol.setPrefWidth(120);
        actionsCol.setCellFactory(param -> new TableCell<>() {
            final Button callBtn = new Button("📞");
            final Button chatBtn = new Button("💬");
            final Button moreBtn = new Button("⋮");

            {
                styleIconButton(callBtn);
                styleIconButton(chatBtn);
                styleIconButton(moreBtn);
            }

            final HBox actionsGroup = new HBox(10, callBtn, chatBtn, moreBtn);

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : actionsGroup);
            }
        });

        table.getColumns().addAll(profileCol, nameCol, statusCol, deliveryIdCol, deliveredCol, vehicleIdCol, actionsCol);

        // Table row hover effect
        table.setRowFactory(tv -> {
            TableRow<Driver> row = new TableRow<>();
            row.hoverProperty().addListener((obs, wasHovered, isNowHovered) -> {
                if (isNowHovered && !row.isEmpty()) {
                    row.setStyle("-fx-background-color: #333a62;");
                } else {
                    row.setStyle("-fx-background-color: transparent;");
                }
            });
            return row;
        });

        // Sample data
         for(Deliverypart deliveryPartner : deldao.getVerifiedDataList("Delivery Partner")) {
            allDrivers.add(new Driver(deliveryPartner.getUsername(), deliveryPartner.getAcceptstatus(), deliveryPartner.getEmail(), 0, deliveryPartner.getVehicalimageurl(), new Image(deliveryPartner.getProfileurl()))
            );
        }  
        table.getItems().addAll(allDrivers);

        VBox centerBox = new VBox(topBar, table);
        centerBox.setSpacing(10);
        centerBox.setPadding(new Insets(12));
        VBox.setVgrow(table, Priority.ALWAYS);

        ScrollPane scrollPane = new ScrollPane(centerBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background: transparent;");

        root.setCenter(scrollPane);

        return root;
    }

    private void filterTable() {
        String searchText = searchField.getText().toLowerCase().trim();
        if (searchText.isEmpty()) {
            table.getItems().setAll(allDrivers);
        } else {
            List<Driver> filtered = allDrivers.stream()
                    .filter(d -> d.getName().toLowerCase().contains(searchText))
                    .collect(Collectors.toList());
            table.getItems().setAll(filtered);
        }
    }

    // Helper: Style all text columns (except profile and actions)
    private void styleTableColumn(TableColumn<?, ?> col) {
        col.setStyle("-fx-text-fill: #E1E4EC; -fx-font-size: 14px; -fx-font-weight: normal;");
        col.setResizable(true);
    }

    // Style dark-themed standard buttons (search, back)
    private void styleDarkButton(Button btn, String bgColor, String fgColor, String hoverColor) {
        btn.setStyle(
                "-fx-background-color: " + bgColor + ";" +
                "-fx-text-fill: " + fgColor + ";" +
                "-fx-font-weight: bold;" +
                "-fx-font-family: 'Segoe UI Semibold';" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 7 18;" +
                "-fx-cursor: hand;"
        );
        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: " + hoverColor + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-family: 'Segoe UI Semibold';" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 7 18;" +
                "-fx-cursor: hand;"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color: " + bgColor + ";" +
                "-fx-text-fill: " + fgColor + ";" +
                "-fx-font-weight: bold;" +
                "-fx-font-family: 'Segoe UI Semibold';" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 7 18;" +
                "-fx-cursor: hand;"
        ));
    }

    // Style icon buttons with transparent background
    private void styleIconButton(Button btn) {
        btn.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-text-fill: #A2A7D9;" +
                "-fx-font-size: 16px;" +
                "-fx-cursor: hand;"
        );
        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: #464A78;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 16px;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-text-fill: #A2A7D9;" +
                "-fx-font-size: 16px;" +
                "-fx-cursor: hand;"
        ));
    }

    // === Driver data model class ===
    public static class Driver {
        private final String name, status, deliveryId, vehicleId;
        private final int deliveredCount;
        private final Image profileImage;

        public Driver(String name, String status, String deliveryId, int deliveredCount, String vehicleId, Image profileImage) {
            this.name = name;
            this.status = status;
            this.deliveryId = deliveryId;
            this.deliveredCount = deliveredCount;
            this.vehicleId = vehicleId;
            this.profileImage = profileImage;
        }

        public String getName() { return name; }
        public String getStatus() { return status; }
        public String getDeliveryId() { return deliveryId; }
        public int getDeliveredCount() { return deliveredCount; }
        public String getVehicleId() { return vehicleId; }
        public Image getProfileImage() { return profileImage; }
    }
}
