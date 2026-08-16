package com.prabhat.model;

import com.google.cloud.firestore.annotation.Exclude;

import javafx.scene.control.TextArea;

public class shopmodel {
    // Basic Fields
    private String msg;
    private String productName;
    private String quantity;

    // Profile Fields
    private String shopName;
    private String ownerName;
    private String address;
    private String email;
    private String password;
    private String roleString;
    private String phoneno;
    
    // ✅ NEW FIELD: Added to store the business classification category
    private String businessType; 
    
    // String to store feedback text instead of TextArea object
    private String feedbackText; 

    // Constructor (Required for Firebase to convert document to object)
    public shopmodel() {}

    // ==========================================
    // GETTERS AND SETTERS
    // ==========================================

    public String getBusinessType() { 
        return businessType; 
    }
    public void setBusinessType(String businessType) { 
        this.businessType = businessType; 
    }

    public String getRoleString() { 
        return roleString; 
    }
    public void setRoleString(String roleString) { 
        this.roleString = roleString; 
    }

    public String getMsg() { 
        return msg; 
    }
    public void setMsg(String msg) { 
        this.msg = msg; 
    }

    public String getFeedbackText() { 
        return feedbackText; 
    }
    public void setFeedbackText(String feedbackText) { 
        this.feedbackText = feedbackText; 
    }

    public String getShopName() { 
        return shopName; 
    }
    public void setShopName(String shopName) { 
        this.shopName = shopName; 
    }

    public String getOwnerName() { 
        return ownerName; 
    }
    public void setOwnerName(String ownerName) { 
        this.ownerName = ownerName; 
    }

    public String getAddress() { 
        return address; 
    }
    public void setAddress(String address) { 
        this.address = address; 
    }

    public String getEmail() { 
        return email; 
    }
    public void setEmail(String email) { 
        this.email = email; 
    }

    public String getPassword() { 
        return password; 
    }
    public void setPassword(String password) { 
        this.password = password; 
    }

    public String getPhoneno() { 
        return phoneno; 
    }
    public void setPhoneno(String phoneno) { 
        this.phoneno = phoneno; 
    }

    public String getProductName() { 
        return productName; 
    }
    public void setProductName(String productName) { 
        this.productName = productName; 
    }

    public String getQuantity() { 
        return quantity; 
    }
    public void setQuantity(String quantity) { 
        this.quantity = quantity; 
    }
    
    // ==========================================
    // LEGACY DEPRECATED ALIASES 
    // (Kept temporarily to prevent compilation breaks in old classes)
    // ==========================================
    
    @Exclude
    public String getContact() { 
        return phoneno; 
    }
    @Exclude
    public void setContact(String contact) { 
        this.phoneno = contact; 
    }

    @Exclude
    public String getLocation() { 
        return address; 
    }
    @Exclude
    public void setLocation(String location) { 
        this.address = location; 
    }

    @Exclude
    public String getProductname() { 
        return productName; 
    }
    @Exclude
    public void setProductname(String productname) { 
        this.productName = productname; 
    }

    @Exclude
    public void FeedbackArea(TextArea feedbackArea) {
        throw new UnsupportedOperationException("Unimplemented method 'FeedbackArea'");
    }
}