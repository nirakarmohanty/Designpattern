package com.nirakar.creational.factory.complaint;
/**
 * PushNotification class
 *
 * @author nmohanty
 *
 */
public class SMSNotification implements Notification {
    @Override
    public void notification(String message) {
        System.out.println("Sending SMS notification: " + message);
    }
}
