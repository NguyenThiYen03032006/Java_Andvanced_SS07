package btvn.btth;
public class FixedDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(double total){

        return total - 50000;
    }
}
