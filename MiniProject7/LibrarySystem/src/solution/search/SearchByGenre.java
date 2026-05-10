package solution.search;

import solution.model.Book;

import java.util.ArrayList;
import java.util.List;

/**
 * OCP - Open-Closed Principle
 * SearchByGenre adalah ekstensi dari SearchStrategy untuk pencarian berdasarkan genre.
 * BookSearcher tertutup untuk modifikasi namun terbuka untuk ekstensi seperti ini.
 */
public class SearchByGenre implements SearchStrategy {

    @Override
    public List<Book> search(List<Book> books, String keyword) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getGenre().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(book);
            }
        }
        return result;
    }
}
