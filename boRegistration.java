package com.prabhat.view;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.firebase.cloud.FirestoreClient;
import com.prabhat.controller.APIController;

import javafx.beans.binding.Bindings;
import javafx.beans.value.ObservableBooleanValue;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class boRegistration {

    public static Firestore Registerdb;

    public Parent createScene(Runnable onBack) {
        // Top Navigation Bar
        HBox navBar = new HBox(20);
        navBar.setPadding(new Insets(20));
        navBar.setStyle("-fx-background-color: transparent");
        navBar.setAlignment(Pos.CENTER_LEFT);

        Text title1 = new Text("NukkadDrop");
        title1.setFill(Color.BROWN);
        title1.setFont(Font.font("Arial", 24));
        title1.setStyle("-fx-font-weight: bold;");
        navBar.getChildren().add(title1);

       /*  Button featuresBtn = new Button("Features");
        Button plansBtn = new Button("Plans");
        Button contactBtn = new Button("Contact Us");

        for (Button btn : new Button[]{featuresBtn, plansBtn, contactBtn}) {
            btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px;");
        }

        navBar.getChildren().addAll(featuresBtn, plansBtn, contactBtn);*/

        // Left Pane (Profile)
       /*  VBox leftPane = new VBox(20);
        leftPane.setAlignment(Pos.TOP_CENTER);
        leftPane.setPadding(new Insets(30));
        leftPane.setPrefWidth(300);
        leftPane.setStyle("-fx-background-color: rgba(255,255,255,0.08); -fx-background-radius: 20;");

        Circle profilePic = new Circle(60, Color.LIGHTGRAY);
        Label profileLabel = new Label("Profile Photo");
        profileLabel.setTextFill(Color.WHITE);
        profileLabel.setFont(Font.font("Arial", 16));

        TextArea companyDescription = new TextArea();
        companyDescription.setPromptText("Company Description");
        companyDescription.setPrefHeight(150);
        companyDescription.setWrapText(true);
        companyDescription.setStyle("-fx-background-radius: 10; -fx-font-size: 14px;");

        leftPane.getChildren().addAll(profilePic, profileLabel, companyDescription);*/

        // Right Pane (Form)
        VBox rightPane = new VBox(12);
        rightPane.setPadding(new Insets(30));
        rightPane.setAlignment(Pos.TOP_LEFT);
        rightPane.setStyle("-fx-background-color: rgba(255,255,100,0.08); -fx-background-radius: 30;");

        Text title = new Text("Business Owner Registration");
        title.setFill(Color.WHITE);
        title.setFont(Font.font("Arial", 30));

        TextField companyName = styledTextField("Enter Company Name");
        companyName.setStyle("-fx-background-color: transparent,-fx-prompt-text-fill:black");
        TextField ownerName = styledTextField("Enter Owner Name");
        ownerName.setStyle("-fx-background-color: transparent,-fx-prompt-text-fill:black");
        TextField companyAddress = styledTextField("Enter Company Address");
        companyAddress.setStyle("-fx-background-color: transparent,-fx-prompt-text-fill:black");

        TextField contact = styledTextField("Enter Contact");
        contact.setStyle("-fx-background-color: transparent,-fx-prompt-text-fill:black");
        contact.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches("\\d{0,10}")) {
                contact.setText(oldVal);
            }
        });

        TextField emailField = styledTextField("Enter Email");
        emailField.setStyle("-fx-background-color: transparent,-fx-prompt-text-fill:black");

        PasswordField password = styledPasswordField("Enter Password");
        password.setStyle("-fx-background-color: transparent,-fx-prompt-text-fill:black");
        PasswordField confirmPassword = styledPasswordField("Confirm Password");
        confirmPassword.setStyle("-fx-background-color: transparent,-fx-prompt-text-fill:black");

        CheckBox termsCheck = new CheckBox("I agree to the Terms & Conditions");
        termsCheck.setTextFill(Color.WHITE);

        Label validationMsg = new Label();
        validationMsg.setTextFill(Color.RED);

        Button registerBtn = new Button("Register");
        registerBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-background-radius: 10;");
        registerBtn.setFont(Font.font("Arial",FontWeight.BOLD ,18));

        ObservableBooleanValue isFormValid = Bindings.createBooleanBinding(() ->
                        !companyName.getText().trim().isEmpty() &&
                        !ownerName.getText().trim().isEmpty() &&
                        !companyAddress.getText().trim().isEmpty() &&
                        contact.getText().matches("\\d{10}") &&
                        emailField.getText().matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$") &&
                        !password.getText().isEmpty() &&
                        password.getText().equals(confirmPassword.getText()) &&
                        termsCheck.isSelected(),
                companyName.textProperty(), ownerName.textProperty(), companyAddress.textProperty(),
                contact.textProperty(), emailField.textProperty(),
                password.textProperty(), confirmPassword.textProperty(),
                termsCheck.selectedProperty()
        );

        // Enable when needed
        // registerBtn.disableProperty().bind(isFormValid.not());

        registerBtn.setOnAction(e -> {
            String cmpName = companyName.getText();
            String ownName = ownerName.getText();
            String cmpAddress = companyAddress.getText();
            String contactStr = contact.getText();
            String email = emailField.getText();
            String role="bussiness_owner";

            boolean success = APIController.signUpWithEmailAndPassword(email,password.getText());

            if (success) {

                Map<String, Object> userData = new HashMap<>();
                userData.put("companyName", cmpName);
                userData.put("ownerName", ownName);
                userData.put("companyAddress", cmpAddress);
                userData.put("number", contactStr);
                userData.put("email", email);

                Registerdb.collection("users").document(email).set(userData);
                validationMsg.setText("Registered successfully!");
            } else {
                validationMsg.setText("Registration failed. Try again.");
            }
        });

        // Back Button
        Button backBtn = new Button("Back");
        backBtn.setStyle("-fx-background-color: transparent; -fx-border-color: white; -fx-text-fill: white;");
        backBtn.setOnAction(e -> onBack.run());

        HBox navButtons = new HBox(15, backBtn);
        navButtons.setAlignment(Pos.CENTER_RIGHT);

        rightPane.getChildren().addAll(
                title,
                labelWithField("Company Name", companyName),
                labelWithField("Owner Name", ownerName),
                labelWithField("Company Address", companyAddress),
                labelWithField("Contact", contact),
                labelWithField("Email", emailField),
                labelWithField("Password", password),
                labelWithField("Confirm Password", confirmPassword),
                termsCheck,
                validationMsg,
                registerBtn,
                navButtons
        );

        // Final Layout
        BorderPane mainLayout = new BorderPane();
        HBox formContent = new HBox(40,  rightPane);
        formContent.setAlignment(Pos.CENTER);
        mainLayout.setTop(navBar);
        mainLayout.setCenter(formContent);

        // ✅ Safe background image loading
        try {
            Image bgImage = new Image(getClass().getResource("/Assets/image/back1.jpg").toExternalForm(), 1550, 850, false, true);
            BackgroundImage backgroundImage = new BackgroundImage(
                    bgImage,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.DEFAULT,
                    BackgroundSize.DEFAULT
            );
            mainLayout.setBackground(new Background(backgroundImage));
        } catch (Exception ex) {
            System.out.println("Background image not found or failed to load.");
            ex.printStackTrace();
        }

        return mainLayout;
    }

    public Map<String, Object> fetchData(String email) {
        Firestore db = FirestoreClient.getFirestore();
        Map<String, Object> data = null;

        try {
            ApiFuture<QuerySnapshot> query = db.collection("users")
                    .whereEqualTo("email", email)
                    .get();
            List<QueryDocumentSnapshot> documents = query.get().getDocuments();

            if (!documents.isEmpty()) {
                data = documents.get(0).getData();
                System.out.println("Fetched user: " + data);
            } else {
                System.out.println("No user found with email: " + email);
            }

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        return data;
    }

    private TextField styledTextField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setMaxWidth(400);
        tf.setStyle("-fx-background-radius: 10; -fx-background-color: white; -fx-font-size: 14px;");
        return tf;
    }

    private PasswordField styledPasswordField(String prompt) {
        PasswordField pf = new PasswordField();
        pf.setPromptText(prompt);
        pf.setMaxWidth(400);
        pf.setStyle("-fx-background-radius: 10; -fx-background-color: white; -fx-font-size: 14px;");
        return pf;
    }

    private VBox labelWithField(String label, Control field) {
        Text lbl = new Text(label);
        lbl.setFill(Color.WHITE);
        lbl.setFont(Font.font("Arial", 16));
        return new VBox(5, lbl, field);
    }
}
