package com.prabhat.model;

import javafx.scene.image.Image;

public class Product {
    private String productName;
    private String productDescription;
    private String productPrice;
    private int productQuantity;
    private String image;
    public String getProductName() {
        return productName;
    }

    public String getImage() {
        return image;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public String getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(String productPrice) {
        this.productPrice = productPrice;
    }

    public int getProductQuantity() {
        return productQuantity;
    }

    public void setProductQuantity(int productQuantity) {
        this.productQuantity = productQuantity;
    }

    public void setImage(String image) {
        this.image = image;
    }
    

    public Product() {

    }

    // Constructor 1: Accepts Image object
    public Product(String productName, String productDescription, String productPrice, String image, int productQuantity) {
        this.productName = productName;
        this.productDescription = productDescription;
        this.productPrice = productPrice;
        this.productQuantity = productQuantity;
        this.image = image;
    }

   

    // Optional: Add setters if needed
}
