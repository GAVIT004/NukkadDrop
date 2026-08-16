package com.prabhat.model;

public class FeedbackData {
    private String userEmail;
    private String productName;
    private int rating;
    private long timestamp;

    public FeedbackData() {
    }

    public FeedbackData(String userEmail, String productName, int rating) {
        this.userEmail = userEmail;
        this.productName = productName;
        this.rating = rating;
        this.timestamp = System.currentTimeMillis();
    }

    // Getters and Setters
    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public long getTimestamp() {
        return timestamp;
    }
}