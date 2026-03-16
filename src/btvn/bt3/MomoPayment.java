package btvn.bt3;

public class MomoPayment implements EWalletPayable{
    @Override
    public void paymentProcess(int amount) {
        System.out.println("Xử lý thanh toán MoMo:" +amount +"- Thành công");
    }
}
