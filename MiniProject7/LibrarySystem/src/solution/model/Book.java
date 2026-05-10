package solution.model;

/**
 * SRP - Single Responsibility Principle
 * Book hanya bertanggung jawab untuk menyimpan data buku.
 * Tidak ada logika bisnis, pencetakan, atau penyimpanan di sini.
 */
public class Book {
    private String id;
    private String title;
    private String author;
    private String genre;

    public Book(String id, String title, String author, String genre) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s by %s (%s)", id, title, author, genre);
    }
}
