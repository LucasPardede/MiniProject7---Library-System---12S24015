package solution.search;

import solution.model.Book;

import java.util.ArrayList;
import java.util.List;

/**
 * OCP - Open-Closed Principle
 * SearchByTitle adalah ekstensi dari SearchStrategy untuk pencarian berdasarkan judul.
 * BookSearcher tidak perlu dimodifikasi untuk menambah strategi ini.
 */
public class SearchByTitle implements SearchStrategy {

    @Override
    public List<Book> search(List<Book> books, String keyword) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(book);
            }
        }
        return result;
    }
}
