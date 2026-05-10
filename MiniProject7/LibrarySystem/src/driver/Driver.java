package driver;

import solution.interfaces.Borrowable;
import solution.item.EBook;
import solution.item.LibraryItem;
import solution.item.PhysicalBook;
import solution.model.Book;
import solution.notification.EmailNotification;
import solution.notification.NotificationService;
import solution.notification.SMSNotification;
import solution.printer.LibraryPrinter;
import solution.repository.BookRepository;
import solution.search.BookSearcher;
import solution.search.SearchByAuthor;
import solution.search.SearchByGenre;
import solution.search.SearchByTitle;
import solution.service.LibraryService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Driver - Titik masuk program Digital Library System (Interaktif).
 *
 * Prinsip SOLID yang didemonstrasikan:
 *   S - SRP : Book, BookRepository, LibraryPrinter
 *   O - OCP : SearchStrategy, SearchByTitle/Author/Genre, BookSearcher
 *   L - LSP : LibraryItem, PhysicalBook, EBook
 *   I - ISP : Borrowable, Returnable, Downloadable
 *   D - DIP : NotificationService, LibraryService
 */
public class Driver {

    // ---------------------------------------------------------------
    // State program (dikelola di Driver, logika bisnis di solution/*)
    // ---------------------------------------------------------------
    private static final Scanner scanner       = new Scanner(System.in);
    private static final BookRepository        repository    = new BookRepository();
    private static final LibraryPrinter        printer       = new LibraryPrinter();
    private static final List<LibraryItem>     itemList      = new ArrayList<>();
    private static       NotificationService   notifService  = new EmailNotification();
    private static       LibraryService        libraryService= new LibraryService(notifService);
    private static       String                currentMember = "";

    // ---------------------------------------------------------------
    // MAIN
    // ---------------------------------------------------------------
    public static void main(String[] args) {
        inisialisasiData();
        tampilanSelamatDatang();
        inputNamaMember();

        boolean running = true;
        while (running) {
            tampilkanMenuUtama();
            int pilihan = bacaInputInt("Masukkan pilihan: ");

            switch (pilihan) {
                case 1:  menuLihatKatalog();          break;
                case 2:  menuCariKatalog();           break;
                case 3:  menuLihatItemPerpustakaan(); break;
                case 4:  menuPinjamBuku();            break;
                case 5:  menuKembalikanBuku();        break;
                case 6:  menuUnduhEBook();            break;
                case 7:  menuPengaturanNotifikasi();  break;
                case 8:  menuGantiMember();           break;
                case 0:
                    System.out.println("\n  Terima kasih, " + currentMember + "! Sampai jumpa.");
                    System.out.println("  ============================================");
                    running = false;
                    break;
                default:
                    System.out.println("\n  [!] Pilihan tidak valid. Silakan coba lagi.");
            }
        }
        scanner.close();
    }

    // ---------------------------------------------------------------
    // INISIALISASI DATA
    // ---------------------------------------------------------------

    /**
     * SRP - BookRepository hanya bertanggung jawab menyimpan data buku.
     *       Book hanya menyimpan atribut data.
     *       LibraryItem (PhysicalBook/EBook) dikelola terpisah dari Book katalog.
     */
    private static void inisialisasiData() {
        // Katalog buku untuk fitur pencarian (OCP)
        repository.addBook(new Book("B001", "Clean Code",               "Robert C. Martin", "Programming"));
        repository.addBook(new Book("B002", "The Pragmatic Programmer",  "Andrew Hunt",      "Programming"));
        repository.addBook(new Book("B003", "Design Patterns",           "Gang of Four",     "Programming"));
        repository.addBook(new Book("B004", "Atomic Habits",             "James Clear",      "Self-Help"));
        repository.addBook(new Book("B005", "Sapiens",                   "Yuval Noah Harari","History"));
        repository.addBook(new Book("B006", "Clean Architecture",        "Robert C. Martin", "Programming"));
        repository.addBook(new Book("B007", "Thinking, Fast and Slow",   "Daniel Kahneman",  "Psychology"));
        repository.addBook(new Book("B008", "The Power of Habit",        "Charles Duhigg",   "Self-Help"));

        // Item fisik: PhysicalBook (LSP + ISP: Borrowable & Returnable)
        itemList.add(new PhysicalBook("P001", "Clean Code",           "Robert C. Martin"));
        itemList.add(new PhysicalBook("P002", "Design Patterns",      "Gang of Four"));
        itemList.add(new PhysicalBook("P003", "Atomic Habits",        "James Clear"));
        itemList.add(new PhysicalBook("P004", "Sapiens",              "Yuval Noah Harari"));

        // Item digital: EBook (LSP + ISP: Downloadable saja)
        itemList.add(new EBook("E001", "The Pragmatic Programmer",   "Andrew Hunt",      "pdf"));
        itemList.add(new EBook("E002", "Clean Architecture",         "Robert C. Martin", "pdf"));
        itemList.add(new EBook("E003", "Thinking, Fast and Slow",    "Daniel Kahneman",  "epub"));
        itemList.add(new EBook("E004", "The Power of Habit",         "Charles Duhigg",   "epub"));
    }

    // ---------------------------------------------------------------
    // TAMPILAN & INPUT AWAL
    // ---------------------------------------------------------------

    private static void tampilanSelamatDatang() {
        System.out.println("============================================================");
        System.out.println("          DIGITAL LIBRARY SYSTEM                           ");
        System.out.println("     Penerapan Prinsip SOLID -- Praktikum PBO              ");
        System.out.println("          Institut Teknologi Del                            ");
        System.out.println("============================================================");
    }

    private static void inputNamaMember() {
        System.out.print("\n  Masukkan nama Anda: ");
        currentMember = scanner.nextLine().trim();
        while (currentMember.isEmpty()) {
            System.out.print("  Nama tidak boleh kosong. Masukkan nama Anda: ");
            currentMember = scanner.nextLine().trim();
        }
        System.out.println("  Selamat datang, " + currentMember + "!");
    }

    // ---------------------------------------------------------------
    // MENU UTAMA
    // ---------------------------------------------------------------

    private static void tampilkanMenuUtama() {
        System.out.println("\n============================================================");
        System.out.println("  Member    : " + currentMember);
        System.out.println("  Notifikasi: " + getNamaNotifikasi());
        System.out.println("============================================================");
        System.out.println("  MENU UTAMA");
        System.out.println("  [1] Lihat Katalog Buku              (SRP)");
        System.out.println("  [2] Cari Buku                       (SRP + OCP)");
        System.out.println("  [3] Lihat Koleksi Item Perpustakaan (LSP)");
        System.out.println("  [4] Pinjam Buku Fisik               (ISP + DIP)");
        System.out.println("  [5] Kembalikan Buku Fisik           (ISP + DIP)");
        System.out.println("  [6] Unduh E-Book                    (ISP + DIP)");
        System.out.println("  [7] Pengaturan Notifikasi           (DIP)");
        System.out.println("  [8] Ganti Member");
        System.out.println("  [0] Keluar");
        System.out.println("------------------------------------------------------------");
    }

    // ---------------------------------------------------------------
    // [1] LIHAT KATALOG -- mendemonstrasikan SRP
    // ---------------------------------------------------------------

    /**
     * SRP - Book hanya menyimpan data.
     *       BookRepository hanya mengambil data.
     *       LibraryPrinter hanya menampilkan data.
     *       Ketiganya punya tanggung jawab tunggal yang terpisah.
     */
    private static void menuLihatKatalog() {
        garis();
        System.out.println("  [SRP] KATALOG BUKU PERPUSTAKAAN");
        System.out.println("  Book=data | Repository=storage | Printer=display");
        garis();
        printer.printBookList(repository.getAllBooks(),
                "Semua Buku (" + repository.getAllBooks().size() + " judul)");
        jeda();
    }

    // ---------------------------------------------------------------
    // [2] CARI BUKU -- mendemonstrasikan OCP
    // ---------------------------------------------------------------

    /**
     * OCP - BookSearcher tidak dimodifikasi ketika strategi baru ditambahkan.
     *       Pengguna memilih strategi pencarian; BookSearcher hanya menerima
     *       abstraksi SearchStrategy, bukan implementasi konkret.
     */
    private static void menuCariKatalog() {
        garis();
        System.out.println("  [OCP] CARI BUKU");
        System.out.println("  BookSearcher terbuka untuk ekstensi strategi baru");
        garis();
        System.out.println("  Pilih strategi pencarian:");
        System.out.println("  [1] Berdasarkan Judul");
        System.out.println("  [2] Berdasarkan Penulis");
        System.out.println("  [3] Berdasarkan Genre");
        System.out.println("  [0] Kembali");

        int pilihan = bacaInputInt("  Pilihan: ");
        if (pilihan == 0) return;

        BookSearcher searcher;
        String labelStrategi;

        switch (pilihan) {
            case 1:
                searcher      = new BookSearcher(new SearchByTitle());
                labelStrategi = "Judul";
                break;
            case 2:
                searcher      = new BookSearcher(new SearchByAuthor());
                labelStrategi = "Penulis";
                break;
            case 3:
                searcher      = new BookSearcher(new SearchByGenre());
                labelStrategi = "Genre";
                break;
            default:
                System.out.println("  [!] Pilihan tidak valid.");
                return;
        }

        System.out.print("  Masukkan kata kunci: ");
        String keyword = scanner.nextLine().trim();
        if (keyword.isEmpty()) {
            System.out.println("  [!] Kata kunci tidak boleh kosong.");
            return;
        }

        List<Book> hasil = searcher.search(repository.getAllBooks(), keyword);
        printer.printBookList(hasil, "Hasil Pencarian " + labelStrategi + ": \"" + keyword + "\"");
        jeda();
    }

    // ---------------------------------------------------------------
    // [3] LIHAT KOLEKSI ITEM -- mendemonstrasikan LSP
    // ---------------------------------------------------------------

    /**
     * LSP - PhysicalBook dan EBook diperlakukan seragam melalui tipe abstrak LibraryItem.
     *       getItemInfo() dan getItemType() dipanggil tanpa instanceof,
     *       dan keduanya menghasilkan output yang benar sesuai subclass masing-masing.
     */
    private static void menuLihatItemPerpustakaan() {
        garis();
        System.out.println("  [LSP] KOLEKSI ITEM PERPUSTAKAAN");
        System.out.println("  PhysicalBook & EBook keduanya adalah LibraryItem yang valid");
        garis();
        System.out.printf("  %-8s %-12s %-28s %-20s %s%n",
                "ID", "Tipe", "Judul", "Penulis", "Status/Format");
        System.out.println("  " + "-".repeat(80));
        for (LibraryItem item : itemList) {
            // LSP: pemanggilan polimorfik, tidak perlu instanceof
            System.out.printf("  %-8s %-12s %-28s %-20s %s%n",
                    item.getItemId(),
                    item.getItemType(),
                    truncate(item.getTitle(), 26),
                    truncate(item.getAuthor(), 18),
                    statusItem(item));
        }
        System.out.println();
        jeda();
    }

    // ---------------------------------------------------------------
    // [4] PINJAM BUKU FISIK -- mendemonstrasikan ISP + DIP
    // ---------------------------------------------------------------

    /**
     * ISP - LibraryService hanya memanggil borrow() jika item mengimplementasikan
     *       Borrowable. EBook tidak mengimplementasikan Borrowable sehingga
     *       tidak bisa dipinjam.
     * DIP - LibraryService bergantung pada NotificationService (abstraksi).
     */
    private static void menuPinjamBuku() {
        garis();
        System.out.println("  [ISP + DIP] PINJAM BUKU FISIK");
        System.out.println("  Hanya item Borrowable yang dapat dipinjam");
        garis();
        tampilkanPhysicalBooksRingkas();

        System.out.print("  Masukkan ID buku yang ingin dipinjam (contoh: P001): ");
        String id = scanner.nextLine().trim().toUpperCase();

        LibraryItem item = cariItemById(id);
        if (item == null) {
            System.out.println("  [!] Item dengan ID \"" + id + "\" tidak ditemukan.");
            jeda();
            return;
        }

        System.out.println("  Memproses peminjaman untuk: " + currentMember);
        libraryService.borrowItem(item, currentMember);
        jeda();
    }

    // ---------------------------------------------------------------
    // [5] KEMBALIKAN BUKU FISIK -- mendemonstrasikan ISP + DIP
    // ---------------------------------------------------------------

    private static void menuKembalikanBuku() {
        garis();
        System.out.println("  [ISP + DIP] KEMBALIKAN BUKU FISIK");
        System.out.println("  Hanya item Returnable yang dapat dikembalikan");
        garis();

        boolean adaYangDipinjam = false;
        System.out.println("  Buku yang sedang dipinjam:");
        for (LibraryItem item : itemList) {
            if (item instanceof Borrowable && !((Borrowable) item).isAvailable()) {
                System.out.println("  -> " + item.getItemInfo());
                adaYangDipinjam = true;
            }
        }

        if (!adaYangDipinjam) {
            System.out.println("  (Tidak ada buku yang sedang dipinjam saat ini)");
            jeda();
            return;
        }

        System.out.print("\n  Masukkan ID buku yang ingin dikembalikan (contoh: P001): ");
        String id = scanner.nextLine().trim().toUpperCase();

        LibraryItem item = cariItemById(id);
        if (item == null) {
            System.out.println("  [!] Item dengan ID \"" + id + "\" tidak ditemukan.");
            jeda();
            return;
        }

        libraryService.returnItem(item, currentMember);
        jeda();
    }

    // ---------------------------------------------------------------
    // [6] UNDUH E-BOOK -- mendemonstrasikan ISP + DIP
    // ---------------------------------------------------------------

    /**
     * ISP - LibraryService hanya memanggil download() jika item mengimplementasikan
     *       Downloadable. PhysicalBook tidak mengimplementasikan Downloadable
     *       sehingga tidak bisa diunduh secara digital.
     */
    private static void menuUnduhEBook() {
        garis();
        System.out.println("  [ISP + DIP] UNDUH E-BOOK");
        System.out.println("  Hanya item Downloadable yang dapat diunduh");
        garis();
        tampilkanEBooksRingkas();

        System.out.print("  Masukkan ID e-book yang ingin diunduh (contoh: E001): ");
        String id = scanner.nextLine().trim().toUpperCase();

        LibraryItem item = cariItemById(id);
        if (item == null) {
            System.out.println("  [!] Item dengan ID \"" + id + "\" tidak ditemukan.");
            jeda();
            return;
        }

        System.out.println("  Memproses unduhan untuk: " + currentMember);
        libraryService.downloadItem(item, currentMember);
        jeda();
    }

    // ---------------------------------------------------------------
    // [7] PENGATURAN NOTIFIKASI -- mendemonstrasikan DIP
    // ---------------------------------------------------------------

    /**
     * DIP - LibraryService bergantung pada abstraksi NotificationService.
     *       Mengganti metode notifikasi (Email <-> SMS) tidak memerlukan
     *       perubahan pada kode LibraryService sama sekali.
     */
    private static void menuPengaturanNotifikasi() {
        garis();
        System.out.println("  [DIP] PENGATURAN NOTIFIKASI");
        System.out.println("  LibraryService bergantung pada abstraksi NotificationService,");
        System.out.println("  bukan implementasi konkret Email/SMS.");
        garis();
        System.out.println("  Metode notifikasi aktif: " + getNamaNotifikasi());
        System.out.println();
        System.out.println("  Pilih metode notifikasi:");
        System.out.println("  [1] Email Notification");
        System.out.println("  [2] SMS Notification");
        System.out.println("  [0] Kembali");

        int pilihan = bacaInputInt("  Pilihan: ");

        switch (pilihan) {
            case 1:
                notifService   = new EmailNotification();
                libraryService = new LibraryService(notifService);
                System.out.println("  [OK] Notifikasi diubah ke: Email");
                System.out.println("  (LibraryService tidak diubah -- hanya abstraksi yang di-inject ulang)");
                break;
            case 2:
                notifService   = new SMSNotification();
                libraryService = new LibraryService(notifService);
                System.out.println("  [OK] Notifikasi diubah ke: SMS");
                System.out.println("  (LibraryService tidak diubah -- hanya abstraksi yang di-inject ulang)");
                break;
            case 0:
                return;
            default:
                System.out.println("  [!] Pilihan tidak valid.");
        }
        jeda();
    }

    // ---------------------------------------------------------------
    // [8] GANTI MEMBER
    // ---------------------------------------------------------------

    private static void menuGantiMember() {
        garis();
        System.out.println("  GANTI MEMBER");
        garis();
        System.out.println("  Member aktif saat ini: " + currentMember);
        System.out.print("  Masukkan nama member baru: ");
        String nama = scanner.nextLine().trim();
        if (nama.isEmpty()) {
            System.out.println("  [!] Nama tidak boleh kosong. Member tidak diganti.");
            jeda();
            return;
        }
        currentMember = nama;
        System.out.println("  [OK] Member diubah ke: " + currentMember);
        jeda();
    }

    // ---------------------------------------------------------------
    // HELPER METHODS
    // ---------------------------------------------------------------

    private static void tampilkanPhysicalBooksRingkas() {
        System.out.printf("  %-8s %-28s %-20s %s%n", "ID", "Judul", "Penulis", "Status");
        System.out.println("  " + "-".repeat(68));
        for (LibraryItem item : itemList) {
            if (item instanceof PhysicalBook) {
                PhysicalBook pb = (PhysicalBook) item;
                System.out.printf("  %-8s %-28s %-20s %s%n",
                        pb.getItemId(),
                        truncate(pb.getTitle(), 26),
                        truncate(pb.getAuthor(), 18),
                        pb.isAvailable() ? "Tersedia" : "Dipinjam");
            }
        }
        System.out.println();
    }

    private static void tampilkanEBooksRingkas() {
        System.out.printf("  %-8s %-28s %-20s %s%n", "ID", "Judul", "Penulis", "Format");
        System.out.println("  " + "-".repeat(68));
        for (LibraryItem item : itemList) {
            if (item instanceof EBook) {
                EBook eb = (EBook) item;
                System.out.printf("  %-8s %-28s %-20s .%s%n",
                        eb.getItemId(),
                        truncate(eb.getTitle(), 26),
                        truncate(eb.getAuthor(), 18),
                        eb.getFormat());
            }
        }
        System.out.println();
    }

    private static LibraryItem cariItemById(String id) {
        for (LibraryItem item : itemList) {
            if (item.getItemId().equalsIgnoreCase(id)) {
                return item;
            }
        }
        return null;
    }

    private static String statusItem(LibraryItem item) {
        if (item instanceof PhysicalBook) {
            return ((PhysicalBook) item).isAvailable() ? "Tersedia" : "Dipinjam";
        } else if (item instanceof EBook) {
            return "." + ((EBook) item).getFormat();
        }
        return "-";
    }

    private static String getNamaNotifikasi() {
        if (notifService instanceof EmailNotification) return "Email";
        if (notifService instanceof SMSNotification)   return "SMS";
        return "Tidak diketahui";
    }

    private static String truncate(String s, int max) {
        return s.length() <= max ? s : s.substring(0, max - 2) + "..";
    }

    private static int bacaInputInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("  [!] Masukkan angka yang valid.");
            }
        }
    }

    private static void garis() {
        System.out.println("------------------------------------------------------------");
    }

    private static void jeda() {
        System.out.print("\n  Tekan Enter untuk kembali ke menu...");
        scanner.nextLine();
    }
}
