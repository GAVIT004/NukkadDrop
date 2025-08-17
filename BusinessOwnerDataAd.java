package com.prabhat.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class BusinessOwnerDataAd {

    // Business/Product/Company Details
    String Pickupaddress;
    String Customeraddress;
    String Productdescription;
    String productWeight;
    String Specialinstruction;
    String Productname;
    String Category;
    String Freshness;
    String Producturl;
    String Description;
    String Price;
    String BusinessName;
    String Email;
    String Contact;
    String GSTIN;
    String Address;
    String CompanyName;
    String OwnerName;
    String CompanyAdd;
    String Password;
    String Plan;
    String SubscriptionStart;
    String Status;
    String roleString;

    // Accepted order history count (static)
    private static ObservableList<Integer> acceptedOrdersHistory = FXCollections.observableArrayList();
    // private static ObservableList<Integer> BusinessOwnerinfo = FXCollections.observableArrayList();

    // Getters and Setters
    public String getPickupaddress() { return Pickupaddress; }
    public void setPickupaddress(String pickupaddress) { Pickupaddress = pickupaddress; }

    public String getCustomeraddress() { return Customeraddress; }
    public void setCustomeraddress(String customeraddress) { Customeraddress = customeraddress; }

    public String getProductdescription() { return Productdescription; }
    public void setProductdescription(String productdescription) { Productdescription = productdescription; }

    public String getproductWeight() { return productWeight; }
    public void setproductWeight(String productWeight) { this.productWeight = productWeight; }

    public String getSpecialinstruction() { return Specialinstruction; }
    public void setSpecialinstruction(String specialinstruction) { Specialinstruction = specialinstruction; }

    public String getProductname() { return Productname; }
    public void setProductname(String productname) { Productname = productname; }

    public String getCategory() { return Category; }
    public void setCategory(String category) { Category = category; }

    public String getFreshness() { return Freshness; }
    public void setFreshness(String freshness) { Freshness = freshness; }

    public String getProducturl() { return Producturl; }
    public void setProducturl(String producturl) { Producturl = producturl; }

    public String getDescription() { return Description; }
    public void setDescription(String description) { Description = description; }

    public String getPrice() { return Price; }
    public void setPrice(String price) { Price = price; }

    public String getBusinessName() { return BusinessName; }
    public void setBusinessName(String businessName) { BusinessName = businessName; }

    public String getEmail() { return Email; }
    public void setEmail(String email) { Email = email; }

    public String getContact() { return Contact; }
    public void setContact(String contact) { Contact = contact; }

    public String getGSTIN() { return GSTIN; }
    public void setGSTIN(String gstin) { GSTIN = gstin; }

    public String getAddress() { return Address; }
    public void setAddress(String address) { Address = address; }

    public String getCompanyName() { return CompanyName; }
    public void setCompanyName(String companyName) { CompanyName = companyName; }

    public String getOwnerName() { return OwnerName; }
    public void setOwnerName(String ownerName) { OwnerName = ownerName; }

    public String getCompanyAdd() { return CompanyAdd; }
    public void setCompanyAdd(String companyAdd) { CompanyAdd = companyAdd; }

    public String getPassword() { return Password; }
    public void setPassword(String password) { Password = password; }

    public String getPlan() { return Plan;}
    public void setPlan(String plan) {Plan = plan;}

    public String getSubscriptionStart() {return SubscriptionStart;}
    public void SubscriptionStart(String subscriptionStart) {SubscriptionStart = subscriptionStart;}

    public String getStatus() {return Status;}
    public void setStatus(String status) {Status = status;}
    

    // Accepted Orders History (static methods)
    public static ObservableList<Integer> getAcceptedOrdersHistory() {
        return acceptedOrdersHistory;
    }

    public static void addAcceptedOrder() {
        int currentCount = acceptedOrdersHistory.isEmpty() ? 1 : acceptedOrdersHistory.get(acceptedOrdersHistory.size() - 1) + 1;
        acceptedOrdersHistory.add(currentCount);
    }
}
