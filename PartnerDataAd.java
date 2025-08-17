package com.prabhat.model;

import java.util.ArrayList;
import java.util.List;

public class PartnerDataAd {

    public static class Partner {
        public String id;
        public String name;
        public String email; // ✅ Added
        public String contact; // ✅ Added
        public String vehicleType;
        public String vehicleNumber;
        public String roleString;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getContact() {
            return contact;
        }

        public void setContact(String contact) {
            this.contact = contact;
        }

        public String getVehicleType() {
            return vehicleType;
        }

        public void setVehicleType(String vehicleType) {
            this.vehicleType = vehicleType;
        }

        public String getVehicleNumber() {
            return vehicleNumber;
        }

        public void setVehicleNumber(String vehicleNumber) {
            this.vehicleNumber = vehicleNumber;
        }

        public String getRoleString() {
            return roleString;
        }

        public void setRoleString(String roleString) {
            this.roleString = roleString;
        }

        public Partner(String id, String name, String email, String contact, String vehicleType, String vehicleNumber) {
            this.id = id;
            this.name = name;
            this.email = email;
            this.contact = contact;
            this.vehicleType = vehicleType;
            this.vehicleNumber = vehicleNumber;
        }
    }

    private static final List<Partner> pendingPartners = new ArrayList<>();
    private static final List<Partner> activePartners = new ArrayList<>();

    static {
        // ✅ Dummy Active Partner
        activePartners.add(new Partner(
                "DP123", "Arjun Verma", "arjun@gmail.com", "9876543210", "Bike", "MH12AB1234"));

        // ✅ Dummy Pending Partner
        pendingPartners.add(new Partner(
                "DP098", "Ravi Kumar", "ravi@gmail.com", "9988776655", "Scooter", "DL45XY6789"));
    }

    public static List<Partner> getPendingPartners() {
        return pendingPartners;
    }

    public static List<Partner> getActivePartners() {
        return activePartners;
    }

    public static void addPendingPartner(Partner partner) {
        pendingPartners.add(partner);
    }

    public static void moveToActive(Partner partner) {
        pendingPartners.remove(partner);
        activePartners.add(partner);
    }

    public static void rejectPartner(Partner partner) {
        pendingPartners.remove(partner);
    }

    public static void removeDeliveryPartner(Deliverypart partner) {
        activePartners.remove(partner);
    }
}
