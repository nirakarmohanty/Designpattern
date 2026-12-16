package com.nirakar.creational.factory.noncomplaint;

public class TestNotificationService {

    public static void main(String[] args) {

        NotificationService notificationService = new NotificationService();

        notificationService.sendNotification("PUSH","Hello, this is a PUSH notification!");

        notificationService.sendNotification("EMAIL","Hello, this is a EMAIL notification!");

        notificationService.sendNotification("SMS","Hello, this is a SMS notification!");
    }
}
