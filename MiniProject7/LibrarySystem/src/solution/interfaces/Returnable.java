package solution.interfaces;

/**
 * ISP - Interface Segregation Principle
 * Returnable adalah interface terpisah untuk pengembalian item.
 * EBook tidak perlu mengimplementasikan ini karena tidak ada konsep pengembalian fisik.
 */
public interface Returnable {
    void returnItem();
}
