package solution.notification;

/**
 * DIP - Dependency Inversion Principle
 * EmailNotification adalah implementasi konkret dari NotificationService.
 * LibraryService tidak mengetahui kelas ini secara langsung,
 * melainkan hanya mengenal abstraksi NotificationService.
 */
public class EmailNotification implements NotificationService {

    @Override
    public void sendNotification(String recipient, String message) {
        System.out.println("  [EMAIL] Kepada: " + recipient + " | Pesan: " + message);
    }
}
