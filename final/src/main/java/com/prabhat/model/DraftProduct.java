package com.prabhat.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DraftProduct {
    private String name;
    private String description;
    private String price;
    private String quantity;
    private String category;
    private String image;
    private String lastSaved;

    public DraftProduct(String name, String description, String price, String quantity, String category, String image) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
        this.image = image;
        
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MMM dd, yyyy - hh:mm a");
        this.lastSaved = dtf.format(LocalDateTime.now());
    }

    // Getters
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getPrice() { return price; }
    public String getQuantity() { return quantity; }
    public String getCategory() { return category; }
    public String getImage() { return image; }
    public String getLastSaved() { return lastSaved; }
}