package solution.notification;

/**
 * DIP - Dependency Inversion Principle
 * SMSNotification adalah implementasi konkret lain dari NotificationService.
 * Mudah untuk beralih dari Email ke SMS tanpa mengubah LibraryService,
 * karena LibraryService hanya bergantung pada abstraksi NotificationService.
 */
public class SMSNotification implements NotificationService {

    @Override
    public void sendNotification(String recipient, String message) {
        System.out.println("  [SMS]   Kepada: " + recipient + " | Pesan: " + message);
    }
}
