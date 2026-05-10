package solution.search;

import solution.model.Book;

import java.util.List;

/**
 * OCP - Open-Closed Principle
 * SearchStrategy adalah interface yang mendefinisikan kontrak pencarian.
 * Kelas terbuka untuk ekstensi (tambah strategi baru) namun tertutup untuk modifikasi.
 * Setiap jenis pencarian baru cukup mengimplementasikan interface ini.
 */
public interface SearchStrategy {
    List<Book> search(List<Book> books, String keyword);
}
