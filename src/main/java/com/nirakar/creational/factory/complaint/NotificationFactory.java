package com.nirakar.creational.factory.complaint;

public class NotificationFactory{
    public static Notification createNotification(String title){
        switch (title.toLowerCase()) {
            case "email":
                return new EmailNotification();
            case "sms":
                return new SMSNotification();
            case "push":
                return new PushNotification();
            default:
                throw new IllegalArgumentException("Invalid notification type");
        }
    }
}
