package btvn.bt1;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Product p1 = new Product(1, "Laptop", 1000);
        Product p2 = new Product(1, "Mouse", 50);

        List<Product> products = Arrays.asList(p1, p2);

        Customer customer = new Customer(
                "Nguyen Van A",
                "a@gmail.com",
                "Ha Noi"
        );

        Order order = new Order("ORD01", customer, products);

        OrderCalculator calculator = new OrderCalculator();
        double total = calculator.calculateTotal(order);
        order.setTotal(total);

        OrderRepository repo = new OrderRepository();
        repo.save(order);

        EmailService emailService = new EmailService();
        emailService.sendEmail(customer, order);

        System.out.println("Total money: " + order.getTotal());
    }
}
