package com.nirakar.creational.factory.noncomplaint;

public class NotificationService {

    public void sendNotification(String type) {

        if (type.equalsIgnoreCase("EMAIL")) {

            EmailNotification emailNotification = new EmailNotification();

            emailNotification.sendNotification();

        } else if (type.equalsIgnoreCase("SMS")) {

            SmsNotification smsNotification = new SmsNotification();

            smsNotification.sendNotification();

        } else if (type.equalsIgnoreCase("PUSH")) {

            PushNotification pushNotification = new PushNotification();

            pushNotification.sendNotification();

        } else {

            System.out.println("Invalid notification type.");
        }
    }
}
