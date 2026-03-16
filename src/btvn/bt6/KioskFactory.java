package btvn.bt6;

import btvn.bt5.*;

public class KioskFactory implements SalesChannelFactory {

    public DiscountStrategy createDiscount() {
        return new PercentageDiscount(5);
    }

    public PaymentMethod createPayment() {
        return new VNPayPayment();
    }

    public NotificationService createNotification() {
        return new PrintInvoiceNotification();
    }
}