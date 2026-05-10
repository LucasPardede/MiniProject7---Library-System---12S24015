package solution.search;

import solution.model.Book;

import java.util.List;

/**
 * OCP - Open-Closed Principle
 * BookSearcher bergantung pada abstraksi SearchStrategy, bukan implementasi konkret.
 * Untuk menambah jenis pencarian baru, kita hanya perlu membuat implementasi
 * SearchStrategy baru, tanpa mengubah BookSearcher.
 */
public class BookSearcher {
    private SearchStrategy strategy;

    public BookSearcher(SearchStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(SearchStrategy strategy) {
        this.strategy = strategy;
    }

    public List<Book> search(List<Book> books, String keyword) {
        return strategy.search(books, keyword);
    }
}
