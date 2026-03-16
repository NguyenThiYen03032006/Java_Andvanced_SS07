package btvn.bt6;

import btvn.bt5.NotificationService;

public class PrintInvoiceNotification implements NotificationService {

    @Override
    public void send(String message, String recipient) {

        System.out.println("In hóa đơn giấy: " + message);
    }
}