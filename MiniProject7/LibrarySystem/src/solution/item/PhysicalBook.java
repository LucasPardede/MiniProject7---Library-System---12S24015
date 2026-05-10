package solution.item;

import solution.interfaces.Borrowable;
import solution.interfaces.Returnable;

/**
 * LSP - Liskov Substitution Principle
 * PhysicalBook dapat menggantikan LibraryItem di mana pun dipakai, tanpa efek tak terduga.
 *
 * ISP - Interface Segregation Principle
 * PhysicalBook hanya mengimplementasikan Borrowable dan Returnable karena
 * buku fisik tidak bisa diunduh (tidak mengimplementasikan Downloadable).
 */
public class PhysicalBook extends LibraryItem implements Borrowable, Returnable {
    private boolean available;
    private String borrowedBy;

    public PhysicalBook(String itemId, String title, String author) {
        super(itemId, title, author);
        this.available = true;
        this.borrowedBy = null;
    }

    @Override
    public void borrow(String memberName) {
        if (available) {
            available = false;
            borrowedBy = memberName;
            System.out.println("  Buku fisik '" + title + "' berhasil dipinjam oleh " + memberName);
        } else {
            System.out.println("  Buku fisik '" + title + "' sedang tidak tersedia (dipinjam oleh " + borrowedBy + ")");
        }
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public void returnItem() {
        if (!available) {
            System.out.println("  Buku fisik '" + title + "' dikembalikan oleh " + borrowedBy);
            available = true;
            borrowedBy = null;
        } else {
            System.out.println("  Buku fisik '" + title + "' sudah tersedia, tidak perlu dikembalikan");
        }
    }

    @Override
    public String getItemInfo() {
        String status = available ? "Tersedia" : "Dipinjam oleh " + borrowedBy;
        return String.format("[%s] %s - %s | Status: %s", itemId, title, author, status);
    }

    @Override
    public String getItemType() {
        return "Buku Fisik";
    }
}
