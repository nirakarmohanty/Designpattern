package com.nirakar.creational.factory.complaint;
/**
 * EmailNotification class
 *
 * @author nmohanty
 *
 */
public class EmailNotification implements Notification{
    @Override
    public void notification(String message) {
        System.out.println("Sending email notification: " + message);
    }
}
