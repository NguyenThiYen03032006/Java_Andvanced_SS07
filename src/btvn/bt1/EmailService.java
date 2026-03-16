package btvn.bt1;
public class EmailService {

    public void sendEmail(Customer customer, Order order) {
        System.out.println("Sending email to " + customer.getEmail());
        System.out.println("Order " + order.getOrderId() + " confirmed!");
    }
}
