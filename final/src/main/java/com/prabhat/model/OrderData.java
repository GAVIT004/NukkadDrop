package com.prabhat.model;

import java.util.List;

/**
 * Model class for order transactions.
 */
public class OrderData {
    private String orderId;
    private String userEmail;
    private String date;
    private String totalAmount;
    private List<String> items;
    private int quantity;
    
    // Updated fields
    private String shopName;
    private String location;
    private String phone;
    private String ownerName;

    // Meta fields
    private String sellerEmail;
    private String status;

    // ✅ ALIAS FIELDS: These exist specifically to match old Firestore document field names
    private String shippingName;
    private String shippingLocation;
    private String shippingPhone;

    public OrderData() {
    }

    public OrderData(String orderId, String userEmail, String date, String totalAmount, 
                     List<String> items, int quantity, String shopName, String location, 
                     String phone, String ownerName, String sellerEmail, String status) {
        this.orderId = orderId;
        this.userEmail = userEmail;
        this.date = date;
        this.totalAmount = totalAmount;
        this.items = items;
        this.quantity = quantity;
        this.shopName = shopName;
        this.location = location;
        this.phone = phone;
        this.ownerName = ownerName;
        this.sellerEmail = sellerEmail;
        this.status = status;
    }

    // ======= Standard Getters and Setters =======

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTotalAmount() { return totalAmount; }
    public void setTotalAmount(String totalAmount) { this.totalAmount = totalAmount; }

    public List<String> getItems() { return items; }
    public void setItems(List<String> items) { this.items = items; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getShopName() { return shopName; }
    public void setShopName(String shopName) { this.shopName = shopName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getSellerEmail() { return sellerEmail; }
    public void setSellerEmail(String sellerEmail) { this.sellerEmail = sellerEmail; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    // ======= ✅ ALIAS SETTERS (Fixes Firestore 'No setter found' warnings) =======

    public void setShippingName(String shippingName) { 
        this.shippingName = shippingName; 
        this.shopName = shippingName; // Sync with new field
    }
    public void setShippingLocation(String shippingLocation) { 
        this.shippingLocation = shippingLocation; 
        this.location = shippingLocation; // Sync with new field
    }
    public void setShippingPhone(String shippingPhone) { 
        this.shippingPhone = shippingPhone; 
        this.phone = shippingPhone; // Sync with new field
    }
}