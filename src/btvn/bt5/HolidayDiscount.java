package btvn.bt5;
public class HolidayDiscount implements DiscountStrategy {

    public double applyDiscount(double total){
        return total - total * 0.15;
    }
}
