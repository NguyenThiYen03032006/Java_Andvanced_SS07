package btvn.bt5;
public class OrderService {

    private OrderRepository repository;
    private NotificationService notification;

    public OrderService(OrderRepository repo,
                        NotificationService notification){

        this.repository = repo;
        this.notification = notification;
    }

    public void processOrder(Order order,
                             DiscountStrategy discount,
                             PaymentMethod payment){

        double total = order.getTotal();

        double finalAmount = discount.applyDiscount(total);

        order.setFinalAmount(finalAmount);

        payment.pay(finalAmount);

        repository.save(order);

        notification.send(
                "Đơn hàng " + order.getId() + " đã được tạo",
                order.getCustomer().getEmail()
        );
    }

    public double getRevenue(){

        double sum = 0;

        for(Order o : repository.findAll())
            sum += o.getFinalAmount();

        return sum;
    }
}
