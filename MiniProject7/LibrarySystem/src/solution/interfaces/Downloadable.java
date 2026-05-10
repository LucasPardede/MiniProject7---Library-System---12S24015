package solution.interfaces;

/**
 * ISP - Interface Segregation Principle
 * Downloadable adalah interface khusus untuk item digital yang bisa diunduh.
 * PhysicalBook tidak perlu mengimplementasikan ini karena tidak relevan.
 */
public interface Downloadable {
    void download(String memberName);
    String getFormat();
}
