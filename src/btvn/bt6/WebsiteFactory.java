package btvn.bt6;

import btvn.bt5.*;

public class WebsiteFactory implements SalesChannelFactory {

    @Override
    public DiscountStrategy createDiscount() {
        return new PercentageDiscount(10);
    }

    @Override
    public PaymentMethod createPayment() {
        return new CreditCardPayment();
    }

    @Override
    public NotificationService createNotification() {
        return new EmailNotification();
    }
}

