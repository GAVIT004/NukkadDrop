package com.prabhat.controller;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.prabhat.dao.bussdao;
import com.prabhat.model.BusinessOwnerDataAd;
import com.prabhat.view.welcomePage;

public class busscontroller {

    private bussdao bussDao = new bussdao();

    /**
     * Registers/Adds a Business Owner
     */
    public boolean adduserrequest(BusinessOwnerDataAd businessOwnerData) {
        try {
            bussDao.addData(businessOwnerData);
            return true;
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Adds a Business Product for the currently logged-in user
     */
    public boolean addBussinessProd(Map<String, Object> prodData) {
        try {
            String userEmail = welcomePage.userEmail;
            if (userEmail != null && !userEmail.isEmpty()) {
                bussDao.updateBusinessData(userEmail, prodData);
                return true;
            }
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Fetches all Business Owners from the DAO
     */
    public List<BusinessOwnerDataAd> getBussinessData() {
        try {
            return bussDao.getAllBusinessOwners();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}