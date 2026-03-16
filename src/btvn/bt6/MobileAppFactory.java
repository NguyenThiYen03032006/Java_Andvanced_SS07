package btvn.bt6;

import btvn.bt5.*;

public class MobileAppFactory implements SalesChannelFactory {

    @Override
    public DiscountStrategy createDiscount() {
        return new PercentageDiscount(15);
    }

    @Override
    public PaymentMethod createPayment() {
        return new MomoPayment();
    }

    @Override
    public NotificationService createNotification() {
        return new PushNotification();
    }
}
