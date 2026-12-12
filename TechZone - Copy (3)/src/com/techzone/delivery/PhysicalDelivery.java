
package com.techzone.delivery;

import java.util.UUID;

public class PhysicalDelivery implements Delivery {

    private String trackingNumber;

    @Override
    public boolean processDelivery(int orderId, String address) {

        if (orderId <= 0 || address == null || address.isBlank()) {
            return false;
        }

        trackingNumber = "TZ-PHYSICAL-" +
                UUID.randomUUID().toString()
                .substring(0, 8).toUpperCase();

        System.out.println("Physical delivery created successfully.");
        System.out.println("Delivery Address: " + address);
        System.out.println("Tracking Number: " + trackingNumber);

        return true;
    }

    @Override
    public String getDeliveryType() {
        return "PHYSICAL";
    }

    @Override
    public String getTrackingNumber() {
        return trackingNumber;
    }
}
