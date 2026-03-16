package btvn.bt6;

import btvn.bt5.DiscountStrategy;
import btvn.bt5.NotificationService;
import btvn.bt5.Order;
import btvn.bt5.PaymentMethod;

public class OrderService {

    public void processOrder(Order order,
                             DiscountStrategy discount,
                             PaymentMethod payment,
                             NotificationService notification) {

        double total = order.getTotal();

        double finalAmount = discount.applyDiscount(total);

        payment.pay(finalAmount);

        notification.send("Đơn hàng thành công", order.getCustomer().getEmail());
    }
}
