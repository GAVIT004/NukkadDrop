package com.prabhat.model;

import com.google.cloud.firestore.annotation.IgnoreExtraProperties;
import com.google.cloud.firestore.annotation.PropertyName;

@IgnoreExtraProperties
public class Deliverypart {

    @PropertyName("username") private String username;
    @PropertyName("email") private String email;
    @PropertyName("mobile") private String contact;
    @PropertyName("address") private String address;
    @PropertyName("licenseImgUrl") private String licenseImgUrl;
    @PropertyName("vehicleType") private String vehicleType;
    @PropertyName("vehicleNo") private String vehicleNo;
    private boolean isVerified;

    public Deliverypart() {}

    // Getters and Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // public String getContact() { return contact; }
    // public void setContact(String contact) { this.contact = contact; }
    // public String getPhoneno() { return contact; } // UI Compatibility
    @PropertyName("mobile")
    public String getContact() { return contact; }

    @PropertyName("mobile")
    public void setContact(String contact) { this.contact = contact; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getLicenseImgUrl() { return licenseImgUrl; }
    public void setLicenseImgUrl(String url) { this.licenseImgUrl = url; }
    public String getLicenceurl() { return licenseImgUrl; } // UI Compatibility

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String type) { this.vehicleType = type; }

    public String getVehicleNo() { return vehicleNo; }
    public void setVehicleNo(String no) { this.vehicleNo = no; }

    public boolean isVerified() { return isVerified; }
    public void setVerified(boolean verified) { this.isVerified = verified; }
}