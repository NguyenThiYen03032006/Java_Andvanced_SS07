package btvn.bt6;
import btvn.bt5.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Chọn kênh bán:");
        System.out.println("1. Website");
        System.out.println("2. Mobile App");
        System.out.println("3. POS");

        int choice = sc.nextInt();

        SalesChannelFactory factory = null;

        switch (choice) {

            case 1:
                factory = new WebsiteFactory();
                System.out.println("Bạn đã chọn kênh Website");
                break;

            case 2:
                factory = new MobileAppFactory();
                System.out.println("Bạn đã chọn kênh Mobile App");
                break;

            case 3:
                factory = new StorePOSFactory();
                System.out.println("Bạn đã chọn kênh POS");
                break;
        }

        DiscountStrategy discount = factory.createDiscount();
        PaymentMethod payment = factory.createPayment();
        NotificationService notification = factory.createNotification();

        Customer customer =
                new Customer("Nguyễn Văn A", "a@example.com", "0123456789");

        Product product =
                new Product("SP01", "Laptop", 15000000, "Điện tử");

        Order order = new Order("ORD01", customer);

        order.addItem(new OrderItem(product, 1));

        OrderService service = new OrderService();

        service.processOrder(order, discount, payment, notification);
    }
}
