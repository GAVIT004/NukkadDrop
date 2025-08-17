package com.prabhat.view;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

import com.prabhat.dao.ProductDao;
import com.prabhat.model.Product;
import com.prabhat.view.OrderPlacedPage;
import javafx.animation.ScaleTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class homepage extends Application {

    private Stage mainStage;
    private StackPane rootStack;
    private VBox profilePopup;
    List<Product> list = new ArrayList<>();

    public homepage(){
        try {
            list = new ProductDao().getDataList("Product");
        } catch (ExecutionException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } 
    }

    // private final String[] productTitles = {
    //         "Handmade Basket", "Eco Clay Pot", "Spice Set", "Wooden Spoon",
    //         "Bamboo Lamp", "Terracotta Vase", "Herbal Soap", "Woven Mat",
    //         "Cane Storage Box", "Neem Comb", "Jute Bag", "Organic Candle"
    // };

    // private final String[] productImages = {
    //         "Assets\\image\\basket.png.png",
    //         "Assets\\image\\claypot.png",
    //         "Assets\\image\\spiceset.jpeg",
    //         "Assets\\image\\spoon.jpg",
    //         "Assets\\image\\bamboo lamp.png",
    //         "Assets\\image\\Terracotta Vase.png",
    //         "Assets\\image\\soap.png",
    //         "Assets\\image\\Woven Mat.png",
    //         "Assets\\image\\Cane Storage Box.png",
    //         "Assets\\image\\Neem Comb.png",
    //         "Assets\\image\\Jute Bag.png",
    //         "Assets\\image\\Organic Candle.png"
    // };

    @Override
    public void start(Stage primaryStage) {
        this.mainStage = primaryStage;

        BorderPane mainContent = createHomePage();

        rootStack = new StackPane(mainContent);
        Scene scene = new Scene(rootStack, 1550, 800);
        primaryStage.setTitle("NukkadDrop - Handmade Product Store");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private BorderPane createHomePage() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #E3F2FD;");

        // ======= Top Bar =======
        HBox topBar = new HBox(15);
        topBar.setPadding(new Insets(15));
        topBar.setStyle("-fx-background-color: #2196F3;");
        topBar.setAlignment(Pos.CENTER_LEFT);

        Label appName = new Label("NukkadDrop");
        appName.setFont(Font.font("Arial", 24));
        appName.setTextFill(Color.WHITE);

        TextField searchBar = new TextField();
        searchBar.setPromptText("Search products...");
        searchBar.setPrefWidth(300);
        searchBar.setStyle("-fx-background-radius: 20; -fx-padding: 8 12;");

        Region leftSpacer = new Region();
        Region rightSpacer = new Region();
        HBox.setHgrow(leftSpacer, Priority.ALWAYS);
        HBox.setHgrow(rightSpacer, Priority.ALWAYS);

        Button notificationBtn = new Button("🔔");
        Button historyBtn = new Button("📜 History");
        Button supportBtn = new Button("❓ Support");
        Button profileBtn = new Button("👤 Profile");

        notificationBtn.setOnAction(e -> {
            Stage currentStage = (Stage) notificationBtn.getScene().getWindow();
            com.prabhat.view.notification.show(currentStage);
        });

        styleIconButton(notificationBtn);
        styleIconButton(historyBtn);
        styleIconButton(supportBtn);
        styleIconButton(profileBtn);

        historyBtn.setOnAction(e -> {
            Stage currentStage = (Stage) historyBtn.getScene().getWindow();
            HistoryPageFinal historyPage = new HistoryPageFinal();
            historyPage.start(currentStage);
        });

        supportBtn.setOnAction(e -> {
            Stage currentStage = (Stage) supportBtn.getScene().getWindow();
            helpsupport.show(currentStage);
        });

        profileBtn.setOnAction(e -> toggleProfilePopup());

        topBar.getChildren().addAll(appName, leftSpacer, searchBar, rightSpacer,
                notificationBtn, historyBtn, supportBtn, profileBtn);
        root.setTop(topBar);

        // ======= Center Content =======
        VBox centerBox = new VBox(20);
        centerBox.setPadding(new Insets(30));

        Label headline = new Label("🔥 Most Sold Items");
        headline.setFont(Font.font("Arial", 28));
        headline.setTextFill(Color.web("#0D47A1"));

        TilePane productGrid = new TilePane();
        productGrid.setHgap(25);
        productGrid.setVgap(25);
        productGrid.setPrefColumns(4);
        productGrid.setAlignment(Pos.CENTER);
        productGrid.setPadding(new Insets(10));

        for (int i = 0; i < list.size(); i++) {
            productGrid.getChildren().add(createProductCard(i));
        }

        ScrollPane scrollPane = new ScrollPane(productGrid);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        centerBox.getChildren().addAll(headline, scrollPane);
        root.setCenter(centerBox);

        return root;
    }

    private VBox createProductCard(int index) {
        VBox productCard = new VBox(10);
        productCard.setPadding(new Insets(15));
        productCard.setAlignment(Pos.CENTER);
        productCard.setStyle(
                "-fx-background-color: white; -fx-background-radius: 15px; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0, 0, 2);");

        ImageView img = new ImageView(new Image(list.get(index).getImage()));
        img.setFitWidth(100);
        img.setFitHeight(100);
        img.setPreserveRatio(true);

        Label title = new Label(list.get(index).getProductName());
        title.setFont(Font.font("Arial", 14));
        title.setTextFill(Color.web("#1976D2"));

        Button viewBtn = new Button("View");
        viewBtn.setStyle("-fx-background-color: #1976D2; -fx-text-fill: white; -fx-background-radius: 8px;");
        viewBtn.setOnAction(e -> showProductDetail(index));

        productCard.setOnMouseEntered(e -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(200), productCard);
            st.setToX(1.07);
            st.setToY(1.07);
            st.play();
            productCard.setStyle(
                    "-fx-background-color: white; -fx-background-radius: 15px; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.35), 12, 0.2, 0, 4);");
        });

        productCard.setOnMouseExited(e -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(200), productCard);
            st.setToX(1.0);
            st.setToY(1.0);
            st.play();
            productCard.setStyle(
                    "-fx-background-color: white; -fx-background-radius: 15px; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0, 0, 2);");
        });

        productCard.getChildren().addAll(img, title, viewBtn);
        return productCard;
    }

    private void showProductDetail(int index) {
        BorderPane detailPage = new BorderPane();
        detailPage.setStyle(
            "-fx-background-color: linear-gradient(to bottom right, #ffffff 0%, #87CEFA 100%);"
        );
        detailPage.setPadding(new Insets(30));

        VBox content = new VBox(20);
        content.setAlignment(Pos.TOP_CENTER);
        content.setPadding(new Insets(20));
        content.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 20;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,135,255,0.25), 15, 0.3, 0, 7);"
        );

        Label title = new Label(list.get(index).getProductName());
        title.setFont(Font.font("Segoe UI Semibold", 28));
        title.setTextFill(Color.web("#0D47A1"));

        ImageView image = new ImageView(new Image(list.get(index).getImage(), 320, 260, true, true));

        Label price = new Label("Price: ₹" + (index + 1) * 100);
        price.setFont(Font.font("Segoe UI", 20));
        price.setTextFill(Color.web("#1E88E5"));

        Label description = new Label(
            "This is a beautifully handcrafted product made by skilled local artisans.\n" +
            "It's perfect for home use or gifting. Durable, elegant, and eco-friendly!"
        );
        description.setWrapText(true);
        description.setFont(Font.font("Segoe UI", 15));
        description.setPadding(new Insets(10, 30, 10, 30));
        description.setTextFill(Color.web("#444444"));

        HBox quantityBox = new HBox(15);
        quantityBox.setAlignment(Pos.CENTER);

        Label quantityLabel = new Label("Quantity:");
        quantityLabel.setFont(Font.font("Segoe UI", 16));
        quantityLabel.setTextFill(Color.web("#0D47A1"));

        TextField quantityField = new TextField("1");
        quantityField.setPrefWidth(50);
        quantityField.setAlignment(Pos.CENTER);
        quantityField.setFont(Font.font("Segoe UI", 16));
        quantityField.setStyle(
            "-fx-background-radius: 6;" +
            "-fx-border-radius: 6;" +
            "-fx-border-color: #87CEFA;" +
            "-fx-border-width: 1.5;" +
            "-fx-prompt-text-fill: derive(-fx-control-inner-background, -30%);" +
            "-fx-text-fill: #0D47A1;"
        );

        Button plusBtn = new Button("+");
        Button minusBtn = new Button("–");

        plusBtn.setFont(Font.font("Segoe UI Semibold", 16));
        minusBtn.setFont(Font.font("Segoe UI Semibold", 16));

        plusBtn.setStyle(
            "-fx-background-color: #87CEFA;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 6;"
        );
        minusBtn.setStyle(
            "-fx-background-color: #87CEFA;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 6;"
        );

        plusBtn.setOnMouseEntered(e -> plusBtn.setStyle(
            "-fx-background-color: #63B8FF;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 6;"
        ));
        plusBtn.setOnMouseExited(e -> plusBtn.setStyle(
            "-fx-background-color: #87CEFA;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 6;"
        ));

        minusBtn.setOnMouseEntered(e -> minusBtn.setStyle(
            "-fx-background-color: #63B8FF;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 6;"
        ));
        minusBtn.setOnMouseExited(e -> minusBtn.setStyle(
            "-fx-background-color: #87CEFA;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 6;"
        ));

        plusBtn.setOnAction(e -> {
            int qty = 1;
            try {
                qty = Integer.parseInt(quantityField.getText());
            } catch (NumberFormatException ignored) {}
            quantityField.setText(String.valueOf(qty + 1));
        });

        minusBtn.setOnAction(e -> {
            int qty = 1;
            try {
                qty = Integer.parseInt(quantityField.getText());
            } catch (NumberFormatException ignored) {}
            if (qty > 1) {
                quantityField.setText(String.valueOf(qty - 1));
            }
        });

        quantityBox.getChildren().addAll(quantityLabel, minusBtn, quantityField, plusBtn);

        HBox actionBox = new HBox(25);
        actionBox.setAlignment(Pos.CENTER);

        Button buyNow = new Button("⚡ Buy Now");
        Button backBtn = new Button("← Back");

        buyNow.setFont(Font.font("Segoe UI Semibold", 18));
        buyNow.setTextFill(Color.WHITE);
        buyNow.setStyle(
            "-fx-background-color: linear-gradient(to right, #2196F3, #21CBF3);" +
            "-fx-background-radius: 30;" +
            "-fx-padding: 12 32;" +
            "-fx-cursor: hand;"
        );
        buyNow.setOnMouseEntered(e -> buyNow.setStyle(
            "-fx-background-color: linear-gradient(to right, #1976D2, #1E88E5);" +
            "-fx-background-radius: 30;" +
            "-fx-padding: 12 32;" +
            "-fx-cursor: hand;"
        ));
        buyNow.setOnMouseExited(e -> buyNow.setStyle(
            "-fx-background-color: linear-gradient(to right, #2196F3, #21CBF3);" +
            "-fx-background-radius: 30;" +
            "-fx-padding: 12 32;" +
            "-fx-cursor: hand;"
        ));

        buyNow.setOnAction(e -> {
            order1 ord = new order1();
            mainStage.setScene(new Scene(ord.createOrderPage(mainStage), 1550, 800));
        });

        backBtn.setFont(Font.font("Segoe UI Semibold", 18));
        backBtn.setTextFill(Color.web("#0D47A1"));
        backBtn.setStyle(
            "-fx-background-color: #F5F5F5;" +
            "-fx-background-radius: 30;" +
            "-fx-padding: 12 36;" +
            "-fx-cursor: hand;"
        );
        backBtn.setOnMouseEntered(e -> backBtn.setStyle(
            "-fx-background-color: #E3F2FD;" +
            "-fx-text-fill: #0D47A1;" +
            "-fx-background-radius: 30;" +
            "-fx-padding: 12 36;" +
            "-fx-cursor: hand;"
        ));
        backBtn.setOnMouseExited(e -> backBtn.setStyle(
            "-fx-background-color: #F5F5F5;" +
            "-fx-text-fill: #0D47A1;" +
            "-fx-background-radius: 30;" +
            "-fx-padding: 12 36;" +
            "-fx-cursor: hand;"
        ));
        backBtn.setOnAction(e -> {
            homepage.show(mainStage);
        });

        actionBox.getChildren().addAll(buyNow, backBtn);

        content.getChildren().addAll(title, image, price, quantityBox, description, actionBox);
        detailPage.setCenter(content);

        mainStage.setScene(new Scene(detailPage, 1550, 800));
    }

    private void toggleProfilePopup() {
        if (profilePopup != null && rootStack.getChildren().contains(profilePopup)) {
            rootStack.getChildren().remove(profilePopup);
            return;
        }

        profilePopup = new VBox(10);
        profilePopup.setPadding(new Insets(12));
        profilePopup.setStyle("-fx-background-color: white; -fx-background-radius: 12px;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0.2, 0, 2);");
        profilePopup.setMaxWidth(220);
        profilePopup.setMaxHeight(180);
        profilePopup.setAlignment(Pos.TOP_CENTER);

        ImageView imageView = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/3135/3135715.png"));
        imageView.setFitWidth(60);
        imageView.setFitHeight(60);

        Label profileTitle = new Label("Profile");
        profileTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        profileTitle.setTextFill(Color.web("#0D47A1"));

        Label name = new Label("Name: Vivek Desale");
        Label phone = new Label("Phone: +91 9876543210");
        Label address = new Label("Address: Nashik, MH");

        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> rootStack.getChildren().remove(profilePopup));
        backBtn.setStyle("-fx-background-color: #E3F2FD; -fx-background-radius: 8px;");

        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle("-fx-background-color: #ef5350; -fx-text-fill: white; -fx-background-radius: 8px;");
        logoutBtn.setOnAction(e -> {
            // Create new welcome page instance
            welcomePage welcome = new welcomePage();
            Stage welcomeStage = new Stage();
            Scene welcomeScene = new Scene(welcome.createScene(welcomeStage), 1550, 800);
            welcomeStage.setScene(welcomeScene);
            welcomeStage.setTitle("NukkadDrop - Login");
            // welcomeStage.setFullScreen(true);
            welcomeStage.show();
            
            // Close the current homepage
            Stage currentStage = (Stage) logoutBtn.getScene().getWindow();
            currentStage.close();
            
            // Remove profile popup if it's open
            rootStack.getChildren().remove(profilePopup);
        });

        profilePopup.getChildren().addAll(imageView, profileTitle, name, phone, address, backBtn, logoutBtn);
        StackPane.setAlignment(profilePopup, Pos.TOP_RIGHT);
        StackPane.setMargin(profilePopup, new Insets(70, 30, 0, 0));

        rootStack.getChildren().add(profilePopup);
    }

    private void styleIconButton(Button button) {
        button.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        button.setStyle("-fx-background-color: white; -fx-text-fill: #1976D2; -fx-background-radius: 20px;");

        button.setOnMouseEntered(e -> {
            button.setScaleX(1.1);
            button.setScaleY(1.1);
            button.setStyle("-fx-background-color: white; -fx-text-fill: #0D47A1; -fx-background-radius: 20px; " +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 6, 0.2, 0, 2);");
        });

        button.setOnMouseExited(e -> {
            button.setScaleX(1.0);
            button.setScaleY(1.0);
            button.setStyle("-fx-background-color: white; -fx-text-fill: #1976D2; -fx-background-radius: 20px;");
        });
    }

    public static void show(Stage stage) {
        homepage home = new homepage();
        home.start(stage);
    }
}