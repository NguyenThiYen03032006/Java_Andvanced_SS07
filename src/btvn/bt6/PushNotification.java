package btvn.bt6;

import btvn.bt5.NotificationService;

public class PushNotification implements NotificationService {

    @Override
    public void send(String message, String recipient) {

        System.out.println("Gửi push notification: " + message);
    }
}
