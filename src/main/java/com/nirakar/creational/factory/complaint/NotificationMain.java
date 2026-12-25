package com.nirakar.creational.factory.complaint;

public class NotificationMain {

    public static void main(String[] args) {

        Notification emailNotification = NotificationFactory.createNotification("EMAIL");

        emailNotification.sendNotification();


        Notification smsNotification = NotificationFactory.createNotification("SMS");

        smsNotification.sendNotification();


        Notification pushNotification = NotificationFactory.createNotification("PUSH");

        pushNotification.sendNotification();
    }
}
