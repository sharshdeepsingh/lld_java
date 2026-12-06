public class WhatsappNotificationService implements NotificationService{

    @Override
    public void sendNotification(String name, String detail) {
        System.out.println("WHATSAPP NOTIFICATION SEND FOR:"+ name + detail);
    }
}
