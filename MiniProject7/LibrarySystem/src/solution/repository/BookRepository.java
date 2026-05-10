package solution.repository;

import solution.model.Book;

import java.util.ArrayList;
import java.util.List;

/**
 * SRP - Single Responsibility Principle
 * BookRepository hanya bertanggung jawab untuk menyimpan dan mengambil data buku.
 * Tidak ada logika pencetakan atau bisnis lainnya.
 */
public class BookRepository {
    private List<Book> books;

    public BookRepository() {
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public Book findById(String id) {
        for (Book book : books) {
            if (book.getId().equalsIgnoreCase(id)) {
                return book;
            }
        }
        return null;
    }
}
