package btvn.bt1;

import java.util.ArrayList;
import java.util.List;

public class OrderRepository {

    private List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        orders.add(order);
        System.out.println("Order saved: " + order.getOrderId());
    }

    public List<Order> getAllOrders() {
        return orders;
    }
}