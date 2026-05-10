package solution.notification;

/**
 * DIP - Dependency Inversion Principle
 * NotificationService adalah abstraksi tingkat tinggi untuk pengiriman notifikasi.
 * LibraryService bergantung pada abstraksi ini, bukan pada implementasi konkret.
 * Hal ini memungkinkan penggantian metode notifikasi tanpa mengubah LibraryService.
 */
public interface NotificationService {
    void sendNotification(String recipient, String message);
}
