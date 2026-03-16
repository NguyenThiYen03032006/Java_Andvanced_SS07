package btvn.bt6;

import btvn.bt5.*;

public class StorePOSFactory implements SalesChannelFactory {

    @Override
    public DiscountStrategy createDiscount() {
        return new FixedDiscount(50000);
    }

    @Override
    public PaymentMethod createPayment() {
        return new CODPayment();
    }

    @Override
    public NotificationService createNotification() {
        return new PrintInvoiceNotification();
    }
}
