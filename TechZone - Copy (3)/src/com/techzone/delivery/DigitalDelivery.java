
package com.techzone.delivery;

import java.util.UUID;

public class DigitalDelivery implements Delivery {

    private String trackingNumber;

    @Override
    public boolean processDelivery(int orderId, String address) {

        if (orderId <= 0) {
            return false;
        }

        trackingNumber = "TZ-DIGITAL-" +
                UUID.randomUUID().toString()
                .substring(0, 8).toUpperCase();

        System.out.println("Digital delivery processed successfully.");
        System.out.println("Digital delivery reference: " + trackingNumber);

        return true;
    }

    @Override
    public String getDeliveryType() {
        return "DIGITAL";
    }

    @Override
    public String getTrackingNumber() {
        return trackingNumber;
    }
}
