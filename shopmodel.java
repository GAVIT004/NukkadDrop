package com.prabhat.model;

import javafx.scene.control.TextArea;

public class shopmodel {
    String Msg;
    TextArea FeedbackArea;
    String Productname;
    String Quantity;

    String ShopName;
    String OwnerName;
    String Address;
    String Contact;
    String Email;
    String Password;
    String Location;
    String Phoneno;
    String roleString;

    public String getRoleString() {
        return roleString;
    }
    public void setRoleString(String roleString) {
        this.roleString = roleString;
    }
    public void setFeedbackArea(TextArea feedbackArea) {
        FeedbackArea = feedbackArea;
    }
    public void setOwnerName(String ownerName) {
        OwnerName = ownerName;
    }
   
    public String getMsg(){
        return Msg;
    }
    public void setMsg(String msg){
        Msg=msg;
    }

    public TextArea getFeedbackArea(){
        return FeedbackArea;
    }
    public void FeedbackArea(TextArea feedbackArea){
        FeedbackArea=feedbackArea;
    }

    public String getShopName(){
        return ShopName;
    }

    public void setShopName(String shopName){
        ShopName=shopName;
    }
    public String getOwnerName(){
        return OwnerName;
    }
    public void OwnerName(String ownerName){
        OwnerName=ownerName;
    }
    public String getAddress(){
        return Address;
    }
    public void setAddress(String address){
        Address=address;
    }
    public String getContact(){
        return Contact;
    }
    public void setContact(String contact){
        Contact=contact;
    }
    public String getEmail(){
        return Email;
    }
    public void setEmail(String email){
      Email=email;
    }
    public String getPassword(){
        return Password;
    }
    public void setPassword(String password){
      Password=password;
    }
    public String getLocation(){
        return Location;
    }
    public void setLocation(String location){
      Location=location;
    }
    public String getPhoneno(){
        return Phoneno;
    }
    public void setPhoneno(String phoneno){
      Phoneno=phoneno;
    }

    public String getProductname(){
        return Productname;
    }
    public void setProductname(String productname){
      Productname=productname;
    }

    public String getQuantity(){
        return Quantity;
    }
    public void setQuantity(String quantity){
      Quantity=quantity;
    }

   









    
}