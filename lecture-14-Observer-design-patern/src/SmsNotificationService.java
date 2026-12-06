public class SmsNotificationService implements NotificationService {
    @Override
    public void sendNotification(String name, String detail) {
        System.out.println("SMS NOTIFICATION SEND FOR:"+ name + detail);

    }
}
