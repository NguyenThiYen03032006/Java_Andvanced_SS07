package btvn.bt2;
public class Main {

    public static void main(String[] args) {

        double total = 1_000_000;

        // PercentageDiscount 10%
        OrderCalculator calc1 =
                new OrderCalculator(new PercentageDiscount(10));

        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng PercentageDiscount 10%");
        System.out.println("Số tiền sau giảm: " + calc1.calculate(total));

        System.out.println();

        // FixedDiscount
        OrderCalculator calc2 =
                new OrderCalculator(new FixedDiscount(50000));

        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng FixedDiscount 50.000");
        System.out.println("Số tiền sau giảm: " + calc2.calculate(total));

        System.out.println();

        // NoDiscount
        OrderCalculator calc3 =
                new OrderCalculator(new NoDiscount());

        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng NoDiscount");
        System.out.println("Số tiền sau giảm: " + calc3.calculate(total));

        System.out.println();

        // HolidayDiscount
        OrderCalculator calc4 =
                new OrderCalculator(new HolidayDiscount());

        System.out.println("Thêm HolidayDiscount 15% (không sửa code cũ)");
        System.out.println("Số tiền sau giảm: " + calc4.calculate(total));
    }
}
