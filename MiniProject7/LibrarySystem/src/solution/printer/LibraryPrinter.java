package solution.printer;

import solution.model.Book;

import java.util.List;

/**
 * SRP - Single Responsibility Principle
 * LibraryPrinter hanya bertanggung jawab untuk menampilkan data ke konsol.
 * Dengan memisahkan printer dari model, perubahan tampilan tidak memengaruhi Book.
 */
public class LibraryPrinter {

    public void printBook(Book book) {
        System.out.println("  " + book.toString());
    }

    public void printBookList(List<Book> books, String header) {
        System.out.println("=== " + header + " ===");
        if (books.isEmpty()) {
            System.out.println("  (Tidak ada buku ditemukan)");
        } else {
            for (Book book : books) {
                printBook(book);
            }
        }
        System.out.println();
    }

    public void printSeparator(String label) {
        System.out.println("\n--- " + label + " ---");
    }
}
