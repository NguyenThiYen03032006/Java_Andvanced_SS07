package btvn.btth;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        while(true){

            System.out.println("\n===== HỆ THỐNG ĐƠN HÀNG =====");
            System.out.println("1. Tạo đơn hàng mới");
            System.out.println("0. Thoát");

            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 0) break;

            if(choice == 1){

                System.out.print("Nhập tên khách hàng: ");
                String name = sc.nextLine();

                System.out.print("Nhập email: ");
                String email = sc.nextLine();

                System.out.print("Nhập tổng tiền đơn hàng: ");
                double total = sc.nextDouble();

                Customer customer = new Customer(name,email);
                Order order = new Order(customer,total);

                System.out.println("\nChọn loại giảm giá:");
                System.out.println("1. Giảm 10%");
                System.out.println("2. Giảm 50000");
                System.out.println("3. Không giảm");

                int d = sc.nextInt();

                DiscountStrategy discount;

                switch(d){
                    case 1: discount = new PercentageDiscount(); break;
                    case 2: discount = new FixedDiscount(); break;
                    default: discount = new NoDiscount();
                }

                System.out.println("\nChọn phương thức thanh toán:");
                System.out.println("1. COD");
                System.out.println("2. Thẻ tín dụng");

                int p = sc.nextInt();

                PaymentMethod payment;

                if(p == 1)
                    payment = new CODPayment();
                else
                    payment = new CreditCardPayment();

                NotificationService notification = new EmailService();
                OrderRepository repo = new FileOrderRepository();

                OrderService service =
                        new OrderService(discount,payment,notification,repo);

                service.processOrder(order);
            }
        }
    }
}
