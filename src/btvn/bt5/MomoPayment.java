package btvn.bt5;

public class MomoPayment implements PaymentMethod {

    public void pay(double amount){
        System.out.println("Thanh toán Momo: " + amount);
    }
}
