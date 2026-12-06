public class EnrollmentService implements StockObserver{

    String name;
    String contact;
    NotificationService notificationService;


    public EnrollmentService(String name,
                             String contact,
                             NotificationService notificationService) {
        this.name = name;
        this.contact = contact;
        this.notificationService = notificationService;
    }

    @Override
    public void update(Product product) {
        notificationService.sendNotification(contact,product.getName()+"is back in STOCK");
    }
}
