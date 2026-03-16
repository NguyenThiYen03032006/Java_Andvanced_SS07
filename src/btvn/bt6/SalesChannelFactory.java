package btvn.bt6;

import btvn.bt5.DiscountStrategy;
import btvn.bt5.NotificationService;
import btvn.bt5.PaymentMethod;

public interface SalesChannelFactory {

    DiscountStrategy createDiscount();

    PaymentMethod createPayment();

    NotificationService createNotification();
}
