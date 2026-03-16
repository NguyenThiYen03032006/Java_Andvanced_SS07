package btvn.bt5;

import java.util.*;

public class Main {

    static List<Product> products = new ArrayList<>();
    static List<Customer> customers = new ArrayList<>();

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        OrderRepository repo = new FileOrderRepository();
        NotificationService notification = new EmailNotification();

        OrderService service = new OrderService(repo, notification);

        while(true){

            System.out.println("""
1.Thêm sản phẩm
2.Thêm khách hàng
3.Tạo đơn hàng
4.Xem đơn hàng
5.Doanh thu
0.Thoát
""");

            int c = sc.nextInt();
            sc.nextLine();

            switch(c){

                case 1:
                    System.out.println("Mã:");
                    String id = sc.nextLine();

                    System.out.println("Tên:");
                    String name = sc.nextLine();

                    System.out.println("Giá:");
                    double price = sc.nextDouble();
                    sc.nextLine();

                    System.out.println("Danh mục:");
                    String cat = sc.nextLine();

                    products.add(new Product(id,name,price,cat));

                    System.out.println("Đã thêm sản phẩm "+id);
                    break;

                case 2:
                    System.out.println("Tên:");
                    String n = sc.nextLine();

                    System.out.println("Email:");
                    String e = sc.nextLine();

                    System.out.println("ĐT:");
                    String p = sc.nextLine();

                    customers.add(new Customer(n,e,p));

                    System.out.println("Đã thêm khách hàng");
                    break;

                case 3:

                    Customer cus = customers.get(0);
                    Product pr = products.get(0);

                    Order order = new Order("ORD001",cus);

                    order.addItem(new OrderItem(pr,1));

                    DiscountStrategy discount =
                            new PercentageDiscount(10);

                    PaymentMethod payment =
                            new CreditCardPayment();

                    service.processOrder(order,discount,payment);

                    new InvoiceGenerator().generate(order);

                    break;

                case 4:

                    for(Order o: repo.findAll())
                        System.out.println(
                                o.getId()+" - "
                                        +o.getCustomer().getName()
                                        +" - "
                                        +o.getFinalAmount()
                        );

                    break;

                case 5:

                    System.out.println(
                            "Tổng doanh thu: "
                                    + service.getRevenue()
                    );
                    break;

                case 0:
                    return;
            }
        }
    }
}
