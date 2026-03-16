package btvn.bt4;

public class Main {

    public static void main(String[] args) {

        OrderRepository repo = new FileOrderRepository();
        NotificationService notification = new EmailService();

        OrderService service = new OrderService(repo, notification);

        Order order1 = new Order("ORD001", "customer@gmail.com");

        System.out.println("Tạo đơn hàng ORD001");
        service.createOrder(order1);
    }
}
