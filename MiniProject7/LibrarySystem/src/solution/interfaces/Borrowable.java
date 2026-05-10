package solution.interfaces;

/**
 * ISP - Interface Segregation Principle
 * Borrowable adalah interface khusus untuk item yang dapat dipinjam secara fisik.
 * Klien tidak dipaksa mengimplementasikan metode yang tidak mereka butuhkan.
 */
public interface Borrowable {
    void borrow(String memberName);
    boolean isAvailable();
}
