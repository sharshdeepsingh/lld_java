
public class Main {

    public static void main(String[] args) {

        System.out.println("\n");
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║       📱  SMART STOCK NOTIFICATION       ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // CREATING PRODUCT
        Product product = new Product("S10 FE", 0);

        System.out.println("\n📦 PRODUCT CREATED");
        System.out.println("   Product Name : S10 FE");
        System.out.println("   Stock Status : OUT OF STOCK");

        // CREATING USERS

        StockObserver Alice = new EnrollmentService(
                "Alice", "9876543210",
                new SmsNotificationService()
        );

        StockObserver Bob = new EnrollmentService(
                "Bob", "bob@hotmail.com",
                new EmailNotificationService()
        );

        StockObserver Charlie = new EnrollmentService(
                "Charlie", "9843123452",
                new WhatsappNotificationService()
        );

        System.out.println("\n👥 REGISTERING CUSTOMERS");
        System.out.println("------------------------------------------");

        product.subscribe(Alice);
        System.out.println("✅ Alice   → Subscribed via SMS");

        product.subscribe(Bob);
        System.out.println("✅ Bob     → Subscribed via Email");

        product.subscribe(Charlie);
        System.out.println("✅ Charlie → Subscribed via WhatsApp");

        System.out.println("------------------------------------------");
        System.out.println("📊 Total Subscribers : 3");

        // ADDING STOCK

        System.out.println("\n");
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║            🚀 STOCK UPDATE               ║");
        System.out.println("╚══════════════════════════════════════════╝");

        System.out.println("📦 Product : S10 FE");
        System.out.println("📥 Adding  : 23 Units");

        product.addStock(23);

        System.out.println("\n");
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║          🎉 PROCESS COMPLETED            ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }
}
