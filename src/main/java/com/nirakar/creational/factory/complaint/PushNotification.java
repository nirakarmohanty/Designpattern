package com.nirakar.creational.factory.complaint;
/**
 * PushNotification class
 *
 * @author nmohanty
 *
 */
public class PushNotification implements Notification {
    @Override
    public void notification(String message) {
        System.out.println("Sending push notification: " + message);
    }

}
