package solution.item;

/**
 * LSP - Liskov Substitution Principle
 * LibraryItem adalah kelas dasar abstrak untuk semua item di perpustakaan.
 * Setiap subclass harus dapat menggantikan LibraryItem tanpa merusak program.
 */
public abstract class LibraryItem {
    protected String itemId;
    protected String title;
    protected String author;

    public LibraryItem(String itemId, String title, String author) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    /**
     * Setiap subclass wajib bisa menampilkan informasinya.
     * LSP: semua subclass harus memenuhi kontrak ini dengan benar.
     */
    public abstract String getItemInfo();

    /**
     * Setiap item memiliki tipe yang berbeda (Fisik / Digital).
     */
    public abstract String getItemType();
}
