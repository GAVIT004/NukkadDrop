package com.prabhat.controller;


import com.prabhat.dao.bussdao;
import com.prabhat.model.BusinessOwnerDataAd;
import com.prabhat.view.helpsupport;
import com.prabhat.view.welcomePage;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class busscontroller {

    private bussdao bussDao = new bussdao();

    // ✅ Only method: Add card application
    public boolean adduserrequest(BusinessOwnerDataAd BusinessOwnerDataAd) {
        try {
            // Use phone number as unique document ID
            bussDao.addData("BusinessOwner", welcomePage.userEmail + "_BusinessOwner", BusinessOwnerDataAd);
            return true;
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean addBussinessProd(Map<String, Object> prodData) {
        try {
            // Use phone number as unique document ID
            bussDao.addBussinessProdData("Product", prodData.get("productName")+"_"+prodData.get("productPrice"), prodData);
            return true;
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<BusinessOwnerDataAd> getBussinessData(String collection) {
        try {
            return bussDao.getBussinessData(collection);
        }catch(Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
