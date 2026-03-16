package btvn.btth;

public class PercentageDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(double total){

        if(total > 1_000_000)
            return total * 0.9;

        return total;
    }
}
