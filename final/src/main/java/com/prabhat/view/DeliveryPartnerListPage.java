package com.prabhat.view;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.firebase.cloud.FirestoreClient;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class DeliveryPartnerListPage {

    private Stage mainStage;
    private String orderIdToAssign;
    private StackPane rootStack;
    private VBox driverListContainer;
    private VBox profilePopup;
    private boolean isProfileVisible = false;
    private List<Driver> allDrivers = new ArrayList<>();

    public void setOrderIdToAssign(String orderId) { this.orderIdToAssign = orderId; }

    public Parent createScene(Stage stage) {
        this.mainStage = stage;
        fetchDriversFromFirestore();

        rootStack = new StackPane();
        rootStack.setStyle("-fx-background-color: #F8FAFC; -fx-font-family: 'Segoe UI', sans-serif;");

        BorderPane mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: transparent;");

        // --- Sidebar ---
        VBox sidebar = new VBox(10);
        sidebar.setPrefWidth(260);
        sidebar.setMinWidth(260);
        sidebar.setPadding(new Insets(25));
        sidebar.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #E2E8F0; -fx-border-width: 0 1 0 0;");

        Text brandLogo = new Text("NukkadDrop.");
        brandLogo.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 22));
        brandLogo.setFill(Color.web("#3498db"));
        VBox.setMargin(brandLogo, new Insets(0, 0, 40, 5));

        sidebar.getChildren().addAll(brandLogo, 
            createSidebarButton("📦", "All Products", false, () -> navigate(new ProductInventoryPage().createScene(mainStage))),
            createSidebarButton("📋", "My Products", false, () -> navigate(new MyProductsPage().createScene(mainStage))),
            createSidebarButton("➕", "Add Product", false, () -> navigate(new addProduct().createScene(mainStage))),
            createSidebarButton("🔔", "Notifications", true, () -> navigate(new notification_bo().createScene(mainStage))),
            createSidebarButton("📈", "Analytics", false, () -> navigate(new analyticsPage_bo().createScene(mainStage)))
        );
        
        Region sideSpacer = new Region();
        VBox.setVgrow(sideSpacer, Priority.ALWAYS);
        sidebar.getChildren().addAll(sideSpacer, createSidebarButton("⚙", "Settings", false, () -> {}));
        
        mainLayout.setLeft(sidebar);

        // --- Top Bar ---
        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(20, 40, 20, 40));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #E2E8F0; -fx-border-width: 0 0 1 0;");

        Button backBtn = new Button("← Back");
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #64748B; -fx-cursor: hand; -fx-font-weight: bold;");
        backBtn.setOnAction(e -> navigate(new notification_bo().createScene(mainStage)));

        Text pageTitle = new Text("Delivery Partners");
        pageTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        pageTitle.setFill(Color.web("#0F172A"));
        
        Region topSpacer = new Region();
        HBox.setHgrow(topSpacer, Priority.ALWAYS);

        Button profileIconBtn = createIconBtn("👤");
        profileIconBtn.setOnAction(e -> toggleProfilePopup());
        
        topBar.getChildren().addAll(backBtn, pageTitle, topSpacer, profileIconBtn);
        mainLayout.setTop(topBar);

        // --- Content ---
        driverListContainer = new VBox(15);
        driverListContainer.setPadding(new Insets(30, 40, 40, 40));
        driverListContainer.getChildren().add(createHeaderRow());

        ScrollPane scrollPane = new ScrollPane(driverListContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        mainLayout.setCenter(scrollPane);

        // Add mainLayout to rootStack and add profile popup
        profilePopup = ProfilePopupFactory.buildProfilePopup(mainStage, new ArrayList<>());
        rootStack.getChildren().addAll(mainLayout, profilePopup);

        return rootStack;
    }

    // --- Helper Methods ---
    private void fetchDriversFromFirestore() {
        new Thread(() -> {
            try {
                Firestore db = FirestoreClient.getFirestore();
                QuerySnapshot query = db.collection("Delivery Partner").get().get();
                allDrivers.clear();
                for (QueryDocumentSnapshot doc : query) {
                    allDrivers.add(new Driver(doc.getString("username"), doc.getString("mobile"), doc.getString("email"), 
                        doc.getString("address"), doc.getString("vehicleType"), doc.getString("vehicleNo"), "Available"));
                }
                Platform.runLater(() -> {
                    for(Driver d : allDrivers) driverListContainer.getChildren().add(createDriverRow(d));
                });
            } catch (Exception e) { e.printStackTrace(); }
        }).start();
    }

    private HBox createHeaderRow() {
        HBox row = new HBox(20);
        row.setPadding(new Insets(15, 20, 15, 20));
        row.setStyle("-fx-background-color: #F1F5F9; -fx-background-radius: 6;");
        row.getChildren().addAll(createHeaderCell("Delivery Partner", 250), createHeaderCell("Mobile Number", 150),
            createHeaderCell("Vehicle Details", 200), createHeaderCell("Status", 100), createHeaderCell("Action", 120));
        return row;
    }

    private Text createHeaderCell(String text, double width) {
        Text t = new Text(text); t.setWrappingWidth(width); t.setStyle("-fx-font-weight: bold; -fx-fill: #64748B;");
        return t;
    }

    private HBox createDriverRow(Driver d) {
        HBox row = new HBox(20);
        row.setPadding(new Insets(22, 20, 22, 20));
        row.setAlignment(Pos.CENTER_LEFT);
        row.setStyle("-fx-background-color: white; -fx-border-color: #F1F5F9; -fx-border-width: 0 0 2 0;");

        HBox identityBlock = new HBox(18, createAvatar(d.name), 
            new VBox(4, new Text(d.name){{setStyle("-fx-font-weight:bold; -fx-font-size:15;");}}, 
                        new Text(d.email){{setStyle("-fx-font-size: 12; -fx-fill: #94A3B8;");}}));
        identityBlock.setPrefWidth(250);
        
        Text phone = new Text((d.phone == null || d.phone.equals("null")) ? "N/A" : "📞 " + d.phone);
        phone.setWrappingWidth(150);
        
        Text vehicle = new Text((d.vehicleType == null) ? "N/A" : d.vehicleType + "\n" + d.vehicleNo);
        vehicle.setWrappingWidth(180);
        
        StackPane statusBadge = new StackPane(new Text("Available"){{setStyle("-fx-fill: #065F46; -fx-font-weight: bold;");}});
        statusBadge.setStyle("-fx-background-color: #DCFCE7; -fx-background-radius: 16; -fx-padding: 6 16;");
        statusBadge.setMaxWidth(90);

        Button assignBtn = new Button("Assign Order");
        assignBtn.setStyle("-fx-background-color: #2563EB; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 16; -fx-cursor: hand;");
        assignBtn.setOnAction(e -> assignOrderToDriver(d, orderIdToAssign));

        row.getChildren().addAll(identityBlock, phone, vehicle, statusBadge, assignBtn);
        return row;
    }

    private StackPane createAvatar(String name) {
        String initials = (name != null && !name.isEmpty()) ? name.substring(0, 1).toUpperCase() : "?";
        Text t = new Text(initials);
        t.setFill(Color.WHITE);
        StackPane avatar = new StackPane(t);
        avatar.setPrefSize(40, 40);
        avatar.setStyle("-fx-background-color: #3498db; -fx-background-radius: 20;");
        return avatar;
    }

    private void assignOrderToDriver(Driver d, String orderId) {
        new Thread(() -> {
            try {
                Firestore db = FirestoreClient.getFirestore();
                Map<String, Object> assignment = new HashMap<>();
                assignment.put("assignedDriverName", d.name);
                assignment.put("assignedDriverEmail", d.email);
                assignment.put("status", "Assigned");
                db.collection("orders").document(orderId).update(assignment).get();
                Platform.runLater(() -> {
                    new Alert(Alert.AlertType.INFORMATION, "Order assigned to " + d.name + "!").show();
                    navigate(new notification_bo().createScene(mainStage));
                });
            } catch (Exception ex) { ex.printStackTrace(); }
        }).start();
    }

    private void navigate(Parent root) { if (mainStage != null) mainStage.getScene().setRoot(root); }
    private void toggleProfilePopup() { isProfileVisible = !isProfileVisible; ProfilePopupFactory.togglePopup(profilePopup, isProfileVisible); }

    private Button createSidebarButton(String i, String t, boolean active, Runnable action) { 
        Button b = new Button(i + "   " + t); 
        b.setMaxWidth(Double.MAX_VALUE); 
        b.setStyle("-fx-background-color: " + (active ? "#EFF6FF" : "transparent") + "; -fx-text-fill: " + (active ? "#2563EB" : "#475569") + "; -fx-padding: 12 15; -fx-alignment: CENTER_LEFT; -fx-cursor: hand; -fx-font-size: 14px; -fx-font-weight: 500;"); 
        b.setOnAction(e -> action.run());
        return b; 
    }
    
    private Button createIconBtn(String icon) { 
        Button btn = new Button(icon); 
        btn.setStyle("-fx-background-color: #F1F5F9; -fx-background-radius: 50%; -fx-min-width: 40px; -fx-cursor: hand;"); 
        return btn; 
    }

    private static class Driver {
        String name, phone, email, address, vehicleType, vehicleNo, status;
        Driver(String name, String phone, String email, String address, String vehicleType, String vehicleNo, String status) { 
            this.name = name; this.phone = phone; this.email = email; this.address = address; this.vehicleType = vehicleType; this.vehicleNo = vehicleNo; this.status = status; 
        }
    }
}