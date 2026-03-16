package btvn.bt3;

public class Main {
    public static void main(String[] args) {
        // thanh toan momo
        PaymentProcessor processor=new PaymentProcessor();
        PaymentMethod cod= new CODPayment();
        processor.process(cod,50000);

        PaymentMethod momo=new MomoPayment();
        processor.process(momo,20000);
    }
}
