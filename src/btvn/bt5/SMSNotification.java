package btvn.bt5;
public class SMSNotification implements NotificationService {

    public void send(String message, String recipient){
        System.out.println("Đã gửi SMS");
    }
}
