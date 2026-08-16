package com.prabhat.model;

import java.util.ArrayList;
import java.util.List;

import com.google.cloud.firestore.annotation.IgnoreExtraProperties;
import com.google.cloud.firestore.annotation.PropertyName;

@IgnoreExtraProperties
public class BusinessOwnerDataAd {

    @PropertyName("ownerName") private String ownerName;
    @PropertyName("companyName") private String companyName;
    @PropertyName("email") private String email;
    @PropertyName("contact") private String contact;
    @PropertyName("address") private String address;
    @PropertyName("businessType") private String businessType;

    // Standard list for Firestore
    private List<Integer> orderHistoryData = new ArrayList<>();

    public BusinessOwnerDataAd() {}

    // --- Mapped Getters & Setters ---

    @PropertyName("ownerName")
    public String getOwnerName() { return ownerName; }
    @PropertyName("ownerName")
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    @PropertyName("companyName")
    public String getBusinessName() { return companyName; }
    @PropertyName("companyName")
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    @PropertyName("email")
    public String getEmail() { return email; }
    @PropertyName("email")
    public void setEmail(String email) { this.email = email; }

    @PropertyName("contact")
    public String getContact() { return contact; }
    @PropertyName("contact")
    public void setContact(String contact) { this.contact = contact; }

    @PropertyName("address")
    public String getAddress() { return address; }
    @PropertyName("address")
    public void setAddress(String address) { this.address = address; }

    @PropertyName("businessType")
    public String getBusinessType() { return businessType; }
    @PropertyName("businessType")
    public void setBusinessType(String businessType) { this.businessType = businessType; }

    public List<Integer> getOrderHistoryData() { return orderHistoryData; }
    public void setOrderHistoryData(List<Integer> orderHistoryData) { this.orderHistoryData = orderHistoryData; }
}