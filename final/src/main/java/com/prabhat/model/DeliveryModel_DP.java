package com.prabhat.model;

public class DeliveryModel_DP {
    private String deliveryId;
    private String pickupLat;
    private String pickupLng;
    private String dropLat;
    private String dropLng;
    private String status;
    private String pickupLocation;
    private String deliveryLocation;
    private String assignedByEmail;

    // Constructor for creating a NEW delivery
    public DeliveryModel_DP(String deliveryId, String pickupLat, String pickupLng, String dropLat, String dropLng) {
        this.deliveryId = deliveryId;
        this.pickupLat = pickupLat;
        this.pickupLng = pickupLng;
        this.dropLat = dropLat;
        this.dropLng = dropLng;
        this.status = "New";
    }

    // UPDATED: Constructor for fetching from FIRESTORE (includes status and locations)
    public DeliveryModel_DP(String deliveryId, String pickupLat, String pickupLng, 
                            String dropLat, String dropLng, String status, 
                            String pickupLocation, String deliveryLocation) {
        this.deliveryId = deliveryId;
        this.pickupLat = pickupLat;
        this.pickupLng = pickupLng;
        this.dropLat = dropLat;
        this.dropLng = dropLng;
        this.status = status != null ? status : "New";
        this.pickupLocation = pickupLocation;
        this.deliveryLocation = deliveryLocation;
    }

    // Getters
    public String getDeliveryId() { return deliveryId; }
    public String getPickupLat() { return pickupLat; }
    public String getPickupLng() { return pickupLng; }
    public String getDropLat() { return dropLat; }
    public String getPickupLocation() { return pickupLocation; }
    public String getDeliveryLocation() { return deliveryLocation; }
    public String getDropLng() { return dropLng; }
    public String getStatus() { return status; }

    // Setters
    public void setDeliveryId(String deliveryId) { this.deliveryId = deliveryId; }
    public void setPickupLat(String pickupLat) { this.pickupLat = pickupLat; }
    public void setPickupLng(String pickupLng) { this.pickupLng = pickupLng; }
    public void setDropLat(String dropLat) { this.dropLat = dropLat; }
    public void setDropLng(String dropLng) { this.dropLng = dropLng; }
    public void setStatus(String status) { this.status = status; }
    public void setPickupLocation(String pickupLocation) { this.pickupLocation = pickupLocation; }
    public void setDeliveryLocation(String deliveryLocation) { this.deliveryLocation = deliveryLocation; }

    public String getAssignedByEmail() { return assignedByEmail; }
    public void setAssignedByEmail(String email) { this.assignedByEmail = email; }
}