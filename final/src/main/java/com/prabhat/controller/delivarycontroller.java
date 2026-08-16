package com.prabhat.controller;

import com.prabhat.dao.delivarydao;
import com.prabhat.model.Deliverypart;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class delivarycontroller {

    private delivarydao deliveryDao = new delivarydao();

    /**
     * ✅ Updated: Registers a Delivery Partner
     * Uses the email from the model to create a unique document.
     */
    public boolean adduserrequest(Deliverypart deliveryPart) {
        try {
            String email = deliveryPart.getEmail();

            if (email == null || email.isEmpty()) {
                System.err.println("Error: Delivery Partner email is missing.");
                return false;
            }

            // Convert model data to Map for the DAO's addData method
            // (Or you can update the DAO to accept the object directly)
            Map<String, Object> data = new HashMap<>();
            data.put("Username", deliveryPart.getUsername());
            data.put("Email", email);
            data.put("contact", deliveryPart.getContact());
            data.put("Password", deliveryPart.getPassword());
            data.put("licenseImgUrl", deliveryPart.getLicenseImgUrl());
            data.put("Profileurl", deliveryPart.getProfileurl());
            data.put("vehicleImgUrl", deliveryPart.getVehicleImgUrl());
            data.put("Acceptstatus", "Pending"); // Default status
            data.put("isVerified", false);
            data.put("roleString", "Delivery Partner");

            deliveryDao.addData(email, data);
            return true;
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }
}