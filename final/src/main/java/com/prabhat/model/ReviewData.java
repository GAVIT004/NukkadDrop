package com.prabhat.model;

/**
 * Model class representing user feedback and star ratings for Firestore serialization.
 */
public class ReviewData {
    private String reviewId;
    private String userEmail;
    private String productName;
    private int rating; // 1 to 5 stars
    private long timestamp;

    // Required default constructor for Firestore reflection
    public ReviewData() {}

    public ReviewData(String reviewId, String userEmail, String productName, int rating, long timestamp) {
        this.reviewId = reviewId;
        this.userEmail = userEmail;
        this.productName = productName;
        this.rating = rating;
        this.timestamp = timestamp;
    }

    // ======= Getters and Setters =======
    public String getReviewId() { return reviewId; }
    public void setReviewId(String reviewId) { this.reviewId = reviewId; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}