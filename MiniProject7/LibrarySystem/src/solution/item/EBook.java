package solution.item;

import solution.interfaces.Downloadable;

/**
 * LSP - Liskov Substitution Principle
 * EBook dapat menggantikan LibraryItem di mana pun dipakai, tanpa merusak perilaku program.
 *
 * ISP - Interface Segregation Principle
 * EBook hanya mengimplementasikan Downloadable karena tidak ada konsep peminjaman
 * dan pengembalian untuk buku digital (tidak mengimplementasikan Borrowable/Returnable).
 */
public class EBook extends LibraryItem implements Downloadable {
    private String format;

    public EBook(String itemId, String title, String author, String format) {
        super(itemId, title, author);
        this.format = format;
    }

    @Override
    public void download(String memberName) {
        System.out.println("  E-Book '" + title + "' (." + format + ") berhasil diunduh oleh " + memberName);
    }

    @Override
    public String getFormat() {
        return format;
    }

    @Override
    public String getItemInfo() {
        return String.format("[%s] %s - %s | Format: .%s (Selalu tersedia)", itemId, title, author, format);
    }

    @Override
    public String getItemType() {
        return "E-Book";
    }
}
