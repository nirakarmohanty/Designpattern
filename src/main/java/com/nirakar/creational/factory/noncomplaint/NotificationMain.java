package com.nirakar.creational.factory.noncomplaint;

public class NotificationMain {

    public static void main(String[] args) {

        NotificationService notificationService = new NotificationService();

        notificationService.sendNotification("EMAIL");

        notificationService.sendNotification("SMS");

        notificationService.sendNotification("PUSH");

        notificationService.sendNotification("INVALID");

    }
}
