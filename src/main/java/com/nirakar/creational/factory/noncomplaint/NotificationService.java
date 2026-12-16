package com.nirakar.creational.factory.noncomplaint;
/**
 * NotificationService class is responsible for sending notifications based on the specified type.
 * It supports three types of notifications: EMAIL, SMS, and PUSH.
 */
public class NotificationService {

    public void sendNotification(String type, String message) {

        if (type.equalsIgnoreCase("EMAIL")) {

            EmailNotification email = new EmailNotification();

            email.sendEmail(message);

        } else if (type.equalsIgnoreCase("SMS")) {

            SMSNotification sms = new SMSNotification();

            sms.sendSMS(message);

        } else if (type.equalsIgnoreCase("PUSH")) {

            PushNotification push = new PushNotification();

            push.sendPush(message);

        } else {
            throw new IllegalArgumentException("Invalid notification type: " + type);
        }
    }
}