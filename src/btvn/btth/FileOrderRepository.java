package btvn.btth;

import btvn.bt5.Order;

public class FileOrderRepository implements OrderRepository {

    @Override
    public void save(Order order){

        System.out.println("Đã lưu đơn hàng vào file.");
    }
}
