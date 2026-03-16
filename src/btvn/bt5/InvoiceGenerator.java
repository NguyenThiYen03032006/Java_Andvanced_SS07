package btvn.bt5;

public class InvoiceGenerator {

    public void generate(Order order){

        System.out.println("=== HÓA ĐƠN ===");

        System.out.println("Khách: " + order.getCustomer().getName());

        for(OrderItem i : order.getItems()){

            System.out.println(
                    i.getProduct().getName()
                            + " - Số lượng: " + i.getQuantity()
                            + " - Đơn giá: " + i.getProduct().getPrice()
                            + " - Thành tiền: " + i.getTotal()
            );
        }

        System.out.println("Tổng tiền: " + order.getTotal());
        System.out.println("Cần thanh toán: " + order.getFinalAmount());
    }
}
