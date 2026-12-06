public class EmailNotificationService implements NotificationService{

    @Override
    public void sendNotification(String name, String detail) {
        System.out.println("EMAIL NOTIFICATION SEND FOR:"+ name + detail);
    }
}
