package com.nirakar.creational.factory.complaint;

public class NotificationFactory {
    public static Notification createNotification(String type) {

        if (type == null || type.isEmpty())

            return null;

        switch (type) {

            case "SMS":

                return new SmsNotification();

            case "EMAIL":

                return new EmailNotification();

            case "PUSH":

                return new PushNotification();

            default:

                throw new IllegalArgumentException("Unknown notification type: " + type);

        }
    }
}
