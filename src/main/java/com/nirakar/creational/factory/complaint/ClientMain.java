package com.nirakar.creational.factory.complaint;
/*
 * ClientMain.java
 * This is the client code that uses the NotificationFactory to create different types of notifications.
 */
public class ClientMain {
    public static void main(String[] args) {

        Notification notification1 = NotificationFactory.createNotification("EMAIL");
        notification1.notification("Hello, this is an EMAIL notification!");

        Notification notification2 = NotificationFactory.createNotification("SMS");
        notification2.notification("Hello, this is a SMS notification!");

        Notification notification3 = NotificationFactory.createNotification("PUSH");
        notification3.notification("Hello, this is a PUSH notification!");
    }
}
