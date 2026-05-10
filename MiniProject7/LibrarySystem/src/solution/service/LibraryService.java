package solution.service;

import solution.interfaces.Borrowable;
import solution.interfaces.Downloadable;
import solution.interfaces.Returnable;
import solution.item.LibraryItem;
import solution.notification.NotificationService;

/**
 * DIP - Dependency Inversion Principle
 * LibraryService adalah modul tingkat tinggi yang bergantung pada abstraksi,
 * bukan implementasi konkret.
 *
 * - Bergantung pada NotificationService (interface), bukan EmailNotification/SMSNotification.
 * - Bergantung pada LibraryItem (abstrak), Borrowable, Returnable, Downloadable (interface).
 *
 * Dengan DIP, kita dapat mengganti implementasi notifikasi kapan saja
 * tanpa menyentuh kode LibraryService.
 */
public class LibraryService {
    private NotificationService notificationService;

    public LibraryService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void borrowItem(LibraryItem item, String memberName) {
        if (item instanceof Borrowable) {
            Borrowable borrowable = (Borrowable) item;
            borrowable.borrow(memberName);
            if (!borrowable.isAvailable()) {
                notificationService.sendNotification(
                    memberName,
                    "Anda berhasil meminjam: '" + item.getTitle() + "'"
                );
            }
        } else {
            System.out.println("  Item '" + item.getTitle() + "' tidak dapat dipinjam secara fisik.");
        }
    }

    public void returnItem(LibraryItem item, String memberName) {
        if (item instanceof Returnable) {
            Returnable returnable = (Returnable) item;
            returnable.returnItem();
            notificationService.sendNotification(
                memberName,
                "Pengembalian '" + item.getTitle() + "' telah dicatat. Terima kasih!"
            );
        } else {
            System.out.println("  Item '" + item.getTitle() + "' tidak memerlukan pengembalian.");
        }
    }

    public void downloadItem(LibraryItem item, String memberName) {
        if (item instanceof Downloadable) {
            Downloadable downloadable = (Downloadable) item;
            downloadable.download(memberName);
            notificationService.sendNotification(
                memberName,
                "Unduhan '" + item.getTitle() + "' (." + downloadable.getFormat() + ") berhasil!"
            );
        } else {
            System.out.println("  Item '" + item.getTitle() + "' tidak tersedia dalam format digital.");
        }
    }
}
