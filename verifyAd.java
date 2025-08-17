package com.prabhat.view;

import com.prabhat.dao.delivarydao;
import com.prabhat.model.Deliverypart;
import com.prabhat.model.PartnerDataAd;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class verifyAd {

    private static delivarydao delDao = new delivarydao();

    public static void show(Stage stage, Deliverypart partner) {
        Label title = new Label("Verify Delivery Partner");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        title.setPadding(new Insets(10, 0, 20, 0));

        ImageView userIcon = new ImageView("https://cdn-icons-png.flaticon.com/512/149/149071.png");
        userIcon.setFitHeight(80);
        userIcon.setFitWidth(80);

        TextField name = createReadOnlyField(partner.getUsername());
        TextField email = createReadOnlyField(partner.getEmail());
        TextField contact = createReadOnlyField(partner.getPhoneno());

        VBox driverInfoBox = new VBox(15,
                userIcon,
                labeledField("Name:", name),
                labeledField("Email:", email),
                labeledField("Contact:", contact));
        driverInfoBox.setPadding(new Insets(20));
        driverInfoBox.setStyle("-fx-background-color: #E3F2FD; -fx-background-radius: 10;");
        driverInfoBox.setPrefWidth(400);

        Label vehicleLabel = new Label("Vehicle Details");
        vehicleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        TextField vehicleType = createReadOnlyField("Four Wheeler");
        TextField vehicleNumber = createReadOnlyField("MH 12 AD 7890");

        VBox vehicleBox = new VBox(15,
                vehicleLabel,
                labeledField("Type:", vehicleType),
                labeledField("Number:", vehicleNumber));
        vehicleBox.setPadding(new Insets(20));
        vehicleBox.setStyle("-fx-background-color: #FFF3E0; -fx-background-radius: 10;");
        vehicleBox.setPrefWidth(400);

        VBox leftSection = new VBox(30, driverInfoBox, vehicleBox);
        leftSection.setPrefWidth(420);

        // Vehicle Image Section
        Label vehicleImagesLabel = new Label("Vehicle Images");
        vehicleImagesLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        // Load vehicle image
        System.out.println("Vehicle img url : " + partner.getVehicalimageurl());

        VBox vehicleImagesBox = new VBox();

        ImageView vehicleImageView;
        String vehicleUrl = partner.getVehicalimageurl();

        if (vehicleUrl != null && !vehicleUrl.trim().isEmpty()) {
            try {
                vehicleImageView = new ImageView(new Image(vehicleUrl));
                vehicleImageView.setFitWidth(200);
                vehicleImageView.setFitHeight(150);
                vehicleImageView.setPreserveRatio(true);
            } catch (Exception e) {
                System.out.println("Failed to load vehicle image: " + e.getMessage());
                vehicleImageView = new ImageView(); // Empty fallback
                Label errorLabel = new Label("Vehicle image couldn't be loaded.");
                vehicleImagesBox = new VBox(10, vehicleImagesLabel, errorLabel);
            }
        } else {
            vehicleImageView = new ImageView(); // Empty fallback
            Label noImageLabel = new Label("Vehicle image not available.");
            vehicleImagesBox = new VBox(10, vehicleImagesLabel, noImageLabel);
        }

        // In case image is successfully loaded
        if (vehicleImageView.getImage() != null) {
            vehicleImagesBox = new VBox(10, vehicleImagesLabel, vehicleImageView);
        }

        // Final styling
        vehicleImagesBox.setPadding(new Insets(20));
        vehicleImagesBox.setStyle("-fx-background-color: #EDE7F6; -fx-background-radius: 10;");
        vehicleImagesBox.setPrefWidth(400);
        vehicleImagesBox.setAlignment(Pos.CENTER);

        // License Image Section - MODIFIED WITH DUMMY IMAGE
        Label licenseLabel = new Label("Driving License");
        licenseLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        VBox licenseBox = new VBox();
        ImageView licenseImageView;

        
        try {
            
            String dummyLicenseUrl = "Assets/image/licence.jpeg";
            licenseImageView = new ImageView(new Image(dummyLicenseUrl));
            licenseImageView.setFitWidth(200);
            licenseImageView.setFitHeight(150);
            licenseImageView.setPreserveRatio(true);
            
            
            // Label dummyNote = new Label("Temporary dummy image for development");
            // dummyNote.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 12));
            // dummyNote.setTextFill(javafx.scene.paint.Color.GRAY);
            
            licenseBox = new VBox(10, licenseLabel, licenseImageView );
            
        } catch (Exception e) {
            System.out.println("Failed to load dummy license image: " + e.getMessage());
            licenseImageView = new ImageView();
            Label errorLabel = new Label("License image couldn't be loaded.");
            licenseBox = new VBox(10, licenseLabel, errorLabel);
        }

        
        /*
        // Original license image loading - kept for future reference
        System.out.println("License img url : " + partner.getVehicalimageurl());
        
        String licenseUrl = partner.getVehicalimageurl();
        if (licenseUrl != null && !licenseUrl.trim().isEmpty()) {
            try {
                licenseImageView = new ImageView(new Image(licenseUrl));
                licenseImageView.setFitWidth(200);
                licenseImageView.setFitHeight(150);
                licenseImageView.setPreserveRatio(true);
                licenseBox = new VBox(10, licenseLabel, licenseImageView);
            } catch (Exception e) {
                System.out.println("Failed to load license image: " + e.getMessage());
                licenseImageView = new ImageView();
                Label errorLabel = new Label("License image couldn't be loaded.");
                licenseBox = new VBox(10, licenseLabel, errorLabel);
            }
        } else {
            licenseImageView = new ImageView();
            Label noImageLabel = new Label("License image not available.");
            licenseBox = new VBox(10, licenseLabel, noImageLabel);
        }
        */

        
        licenseBox.setPadding(new Insets(20));
        licenseBox.setStyle("-fx-background-color: #EDE7F6; -fx-background-radius: 10;");
        licenseBox.setPrefWidth(400);
        licenseBox.setAlignment(Pos.CENTER);

        Region spacer = new Region();
        spacer.setMinHeight(20);

        VBox rightSection = new VBox(20, vehicleImagesBox, spacer, licenseBox);
        rightSection.setPrefWidth(420);

        HBox topSection = new HBox(40, leftSection, rightSection);
        topSection.setAlignment(Pos.TOP_CENTER);

        Button verifyBtn = new Button("✅ Verify Partner");
        Button rejectBtn = new Button("❌ Reject Partner");
        Button backBtn = new Button("← Back");

        setButtonStyleWithHover(verifyBtn, "#43A047");
        setButtonStyleWithHover(rejectBtn, "#E53935");
        setButtonStyleWithHover(backBtn, "#1E88E5");

        verifyBtn.setOnAction(e -> {
            delDao.updateDeliveryPartnerStatus(partner.getEmail(), "isVerified", true);
            Delivery_partner_page.show(stage);
        });

        rejectBtn.setOnAction(e -> {
            delDao.deleteDeliveryPartner("Delivery Partner", partner.getEmail() + "_DeliveryPartner");
            Delivery_partner_page.show(stage); 
        });

        backBtn.setOnAction(e -> {
            Delivery_partner_page.show(stage);
        });

        HBox buttonBox = new HBox(20, verifyBtn, rejectBtn);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(30, 0, 10, 0));

        VBox root = new VBox(30, title, topSection, buttonBox, backBtn);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: #FAFAFA;");
        root.setAlignment(Pos.TOP_CENTER);

        Scene scene = new Scene(root, 1550, 800);
        stage.setScene(scene);
        stage.setTitle("Verify Partner");
        stage.show();
    }

    private static TextField createReadOnlyField(String value) {
        TextField field = new TextField(value);
        field.setEditable(false);
        field.setFocusTraversable(false);
        field.setStyle("-fx-opacity: 1; -fx-background-color: #f5f5f5;");
        return field;
    }

    private static HBox labeledField(String labelText, TextField field) {
        Label label = new Label(labelText);
        label.setMinWidth(100);
        HBox box = new HBox(10, label, field);
        box.setAlignment(Pos.CENTER_LEFT);
        return box;
    }

    private static void setButtonStyleWithHover(Button button, String bgColor) {
        button.setStyle("-fx-background-color: " + bgColor
                + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 8;");
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: " + bgColor
                + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 8; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0.5, 0, 2);"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: " + bgColor
                + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 8;"));
    }
}