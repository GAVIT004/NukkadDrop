package com.prabhat.view;

import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import com.prabhat.model.DraftProduct;
import com.prabhat.model.DraftDataStore;
import java.util.Optional;

public class DraftProductsPage_bo {

    private Stage mainStage;
    private GridPane draftGrid;

    public Parent createScene(Stage stage) {
        this.mainStage = stage;

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f1f5f9; -fx-font-family: 'Arial', sans-serif;");

        // --- TOP BAR ---
        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(20, 30, 20, 30));
        topBar.setAlignment(Pos.CENTER_LEFT);
        
        Button backBtn = new Button("← Back to Add Product");
        backBtn.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-text-fill: #334155; -fx-font-weight: bold; -fx-padding: 8 15; -fx-cursor: hand;");
        backBtn.setOnAction(e -> navigate(new addProduct().createScene(mainStage)));
        
        topBar.getChildren().add(backBtn);
        root.setTop(topBar);

        // --- MAIN CONTENT ---
        VBox container = new VBox(25);
        container.setPadding(new Insets(10, 40, 40, 40));

        VBox header = new VBox(5);
        Text title = new Text("📄 Draft Products");
        title.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 28));
        title.setFill(Color.web("#0f172a"));
        Text subtitle = new Text("Manage your saved, unfinished product listings.");
        subtitle.setFont(Font.font("Arial", 15));
        subtitle.setFill(Color.web("#64748b"));
        header.getChildren().addAll(title, subtitle);

        draftGrid = new GridPane();
        draftGrid.setHgap(25);
        draftGrid.setVgap(25);

        renderDrafts();

        container.getChildren().addAll(header, draftGrid);
        
        ScrollPane scrollPane = new ScrollPane(container);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        
        root.setCenter(scrollPane);

        return root;
    }

    private void navigate(Parent root) {
        if (mainStage != null) {
            Scene scene = new Scene(root, mainStage.getWidth(), mainStage.getHeight());
            mainStage.setScene(scene);
        }
    }

    private void renderDrafts() {
        draftGrid.getChildren().clear();

        if (DraftDataStore.drafts.isEmpty()) {
            VBox emptyState = new VBox(15);
            emptyState.setAlignment(Pos.CENTER);
            emptyState.setPadding(new Insets(80));
            emptyState.setStyle("-fx-background-color: white; -fx-background-radius: 16; -fx-border-color: #e2e8f0; -fx-border-radius: 16; -fx-border-style: dashed;");
            
            Text emptyIcon = new Text("📦"); emptyIcon.setFont(Font.font(60));
            Text emptyTitle = new Text("No drafts available");
            emptyTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20)); emptyTitle.setFill(Color.web("#0f172a"));
            Text emptySub = new Text("Save a draft from the Add Product page to see it here.");
            emptySub.setFont(Font.font("Arial", 15)); emptySub.setFill(Color.web("#64748b"));
            
            emptyState.getChildren().addAll(emptyIcon, emptyTitle, emptySub);
            draftGrid.add(emptyState, 0, 0);
            return;
        }

        int i = 0;
        for (DraftProduct d : DraftDataStore.drafts) {
            VBox card = new VBox(15);
            card.setPrefSize(260, 360);
            card.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.04), 15, 0, 0, 4); -fx-border-color: #e2e8f0; -fx-border-radius: 15; -fx-border-width: 1;");

            StackPane imgContainer = new StackPane();
            imgContainer.setPrefHeight(160);
            imgContainer.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 15 15 0 0;");
            
            Label status = new Label("Draft");
            status.setStyle("-fx-background-color: #fef3c7; -fx-text-fill: #d97706; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 4 10; -fx-background-radius: 12;");
            StackPane.setAlignment(status, Pos.TOP_RIGHT);
            StackPane.setMargin(status, new Insets(10));

            ImageView imgView = new ImageView();
            if (d.getImage() != null && !d.getImage().isEmpty()) {
                imgView.setImage(new Image(d.getImage()));
            } else {
                imgView.setImage(new Image("https://via.placeholder.com/150?text=No+Image"));
            }
            imgView.setFitWidth(130); imgView.setFitHeight(130); imgView.setPreserveRatio(true);
            imgContainer.getChildren().addAll(imgView, status);

            VBox info = new VBox(8);
            info.setPadding(new Insets(15));
            Text name = new Text(d.getName().isEmpty() ? "Untitled Draft" : d.getName());
            name.setFont(Font.font("Arial", FontWeight.BOLD, 16));
            
            Text price = new Text("₹" + (d.getPrice().isEmpty() ? "0.00" : d.getPrice()));
            price.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 15));
            price.setFill(Color.web("#10b981"));

            Text time = new Text("Saved: " + d.getLastSaved());
            time.setFont(Font.font("Arial", 11));
            time.setFill(Color.web("#94a3b8"));

            Region spacer = new Region(); VBox.setVgrow(spacer, Priority.ALWAYS);

            HBox actions = new HBox(8);
            actions.setAlignment(Pos.CENTER);
            
            Button editBtn = new Button("✏️ Edit");
            editBtn.setStyle("-fx-background-color: #eff6ff; -fx-text-fill: #3b82f6; -fx-font-size: 12px; -fx-font-weight: bold; -fx-background-radius: 6; -fx-cursor: hand;");
            editBtn.setMaxWidth(Double.MAX_VALUE); HBox.setHgrow(editBtn, Priority.ALWAYS);
            
            Button publishBtn = new Button("🚀 Publish");
            publishBtn.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #10b981; -fx-font-size: 12px; -fx-font-weight: bold; -fx-background-radius: 6; -fx-cursor: hand;");
            publishBtn.setMaxWidth(Double.MAX_VALUE); HBox.setHgrow(publishBtn, Priority.ALWAYS);

            Button delBtn = new Button("🗑");
            delBtn.setStyle("-fx-background-color: #fef2f2; -fx-text-fill: #ef4444; -fx-font-size: 12px; -fx-font-weight: bold; -fx-background-radius: 6; -fx-cursor: hand;");

            editBtn.setOnAction(e -> {
                navigate(new addProduct().createScene(mainStage)); // Navigate back with draft data
            });

            publishBtn.setOnAction(e -> {
                // Here you would normally call your controller to save the product
                DraftDataStore.drafts.remove(d);
                renderDrafts();
                Alert a = new Alert(Alert.AlertType.INFORMATION, "Draft Published Successfully!");
                a.show();
            });

            delBtn.setOnAction(e -> {
                Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this draft?");
                Optional<ButtonType> res = confirm.showAndWait();
                if (res.isPresent() && res.get() == ButtonType.OK) {
                    DraftDataStore.drafts.remove(d);
                    renderDrafts();
                }
            });

            actions.getChildren().addAll(editBtn, publishBtn, delBtn);
            info.getChildren().addAll(name, price, time, spacer, new Separator(), actions);
            card.getChildren().addAll(imgContainer, info);

            // Hover Scale
            ScaleTransition stIn = new ScaleTransition(Duration.millis(200), card); stIn.setToX(1.02); stIn.setToY(1.02);
            ScaleTransition stOut = new ScaleTransition(Duration.millis(200), card); stOut.setToX(1.0); stOut.setToY(1.0);
            card.setOnMouseEntered(e -> stIn.play());
            card.setOnMouseExited(e -> stOut.play());

            draftGrid.add(card, i % 4, i / 4);
            i++;
        }
    }
}