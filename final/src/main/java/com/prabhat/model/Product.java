package com.prabhat.model;

import java.util.ArrayList;
import java.util.List;

public class Product {
    private String productName;
    private String productDescription;
    private String productPrice;
    private int productQuantity;
    private String productCategory;
    private String uploadedBy;
    
    // Firestore will map the "mediaList" array here
    private List<String> mediaList = new ArrayList<>(); 
    
    // Firestore will map the "image" string field here
    private String image;

    public Product() {}

    // Getters and Setters
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getProductDescription() { return productDescription; }
    public void setProductDescription(String productDescription) { this.productDescription = productDescription; }

    public String getProductPrice() { return productPrice; }
    public void setProductPrice(String productPrice) { this.productPrice = productPrice; }

    public int getProductQuantity() { return productQuantity; }
    public void setProductQuantity(int productQuantity) { this.productQuantity = productQuantity; }

    public String getProductCategory() { return productCategory; }
    public void setProductCategory(String productCategory) { this.productCategory = productCategory; }

    public String getUploadedBy() { return uploadedBy; }
    public void setUploadedBy(String uploadedBy) { this.uploadedBy = uploadedBy; }

    public List<String> getMediaList() { return mediaList; }
    public void setMediaList(List<String> mediaList) { 
        this.mediaList = (mediaList != null) ? mediaList : new ArrayList<>(); 
    }

    public String getImage() { 
        if (mediaList != null && !mediaList.isEmpty()) {
            String path = mediaList.get(0);
            return (path != null) ? path : ""; 
        }
        return (image != null) ? image : ""; 
    }
    
    public void setImage(String image) { this.image = image; }

    /**
     * UI BRIDGE METHOD
     * This checks both fields to ensure the UI renders correctly 
     * regardless of which image format is stored in the database.
     */
    public String getDisplayImage() {
    // 1. If mediaList exists and is not empty, return the first one
    if (this.mediaList != null && !this.mediaList.isEmpty()) {
        return this.mediaList.get(0);
    }
    // 2. Fallback to the single image field
    return (this.image != null) ? this.image : "";
}
}