
// ✅ DeliveryModel.java
package com.prabhat.view;

public class DeliveryModel_DP {
    private String deliveryId;
    private String pickupLat;
    private String pickupLng;
    private String dropLat;
    private String dropLng;
    private String status;

    public DeliveryModel_DP(String deliveryId, String pickupLat, String pickupLng, String dropLat, String dropLng) {
        this.deliveryId = deliveryId;
        this.pickupLat = pickupLat;
        this.pickupLng = pickupLng;
        this.dropLat = dropLat;
        this.dropLng = dropLng;
        this.status = "New";
    }

    public String getDeliveryId() { return deliveryId; }
    public String getPickupLat() { return pickupLat; }
    public String getPickupLng() { return pickupLng; }
    public String getDropLat() { return dropLat; }
    public String getDropLng() { return dropLng; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }
}
