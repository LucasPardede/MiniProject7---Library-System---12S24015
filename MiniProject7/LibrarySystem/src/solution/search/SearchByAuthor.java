package solution.search;

import solution.model.Book;

import java.util.ArrayList;
import java.util.List;

/**
 * OCP - Open-Closed Principle
 * SearchByAuthor adalah ekstensi dari SearchStrategy untuk pencarian berdasarkan penulis.
 * Menambah fitur pencarian baru tanpa mengubah kode yang sudah ada.
 */
public class SearchByAuthor implements SearchStrategy {

    @Override
    public List<Book> search(List<Book> books, String keyword) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(book);
            }
        }
        return result;
    }
}
