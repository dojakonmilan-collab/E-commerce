
package com.techzone.delivery;

public interface Delivery {

    boolean processDelivery(int orderId, String address);

    String getDeliveryType();

    String getTrackingNumber();
}
