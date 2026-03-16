package ra;

public class OrdersService {
    //PaymentMethod method=new VCBPayment(); ko khoi tao doi tuong cu the
    PaymentMethod method;// goi chung chung xong truyen tu ben ngoai
    public OrdersService(PaymentMethod method){
        this.method=method;
    }

    public void setMethod(PaymentMethod method) {
        this.method = method;
    }

    void createdOrder(){

    };
}
