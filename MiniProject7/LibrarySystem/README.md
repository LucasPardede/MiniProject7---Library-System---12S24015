# Digital Library System
### Praktikum Pemrograman Berorientasi Objek — Prinsip SOLID
**Institut Teknologi Del | Program Studi Sarjana Sistem Informasi**

---

## Daftar Isi
1. [Deskripsi Program](#deskripsi-program)
2. [Struktur Proyek](#struktur-proyek)
3. [Cara Kompilasi dan Menjalankan](#cara-kompilasi-dan-menjalankan)
4. [Penjelasan Prinsip SOLID](#penjelasan-prinsip-solid)
   - [S — Single Responsibility Principle](#s--single-responsibility-principle-srp)
   - [O — Open-Closed Principle](#o--open-closed-principle-ocp)
   - [L — Liskov Substitution Principle](#l--liskov-substitution-principle-lsp)
   - [I — Interface Segregation Principle](#i--interface-segregation-principle-isp)
   - [D — Dependency Inversion Principle](#d--dependency-inversion-principle-dip)
5. [Output Program](#output-program)
6. [Referensi](#referensi)

---

## Deskripsi Program

**Digital Library System** adalah simulasi sistem perpustakaan digital yang mengelola koleksi buku fisik dan e-book. Sistem ini mampu:

- Menyimpan dan menampilkan katalog buku
- Mencari buku berdasarkan judul, penulis, atau genre
- Meminjamkan dan mengembalikan buku fisik
- Mengunduh e-book
- Mengirimkan notifikasi melalui Email atau SMS

Program ini dirancang secara khusus untuk mendemonstrasikan kelima prinsip **SOLID** dalam konteks Object-Oriented Programming menggunakan bahasa **Java**.

---

## Struktur Proyek

```
DigitalLibrarySystem/
├── Makefile                            <- Skrip build dan run
├── README.md                           <- Dokumentasi ini
├── src/
│   ├── driver/
│   │   └── Driver.java                 <- Titik masuk program (main)
│   └── solution/
│       ├── interfaces/
│       │   ├── Borrowable.java         <- ISP: kontrak peminjaman
│       │   ├── Returnable.java         <- ISP: kontrak pengembalian
│       │   └── Downloadable.java       <- ISP: kontrak unduhan
│       ├── item/
│       │   ├── LibraryItem.java        <- LSP: kelas dasar abstrak
│       │   ├── PhysicalBook.java       <- LSP + ISP: buku fisik
│       │   └── EBook.java              <- LSP + ISP: buku digital
│       ├── model/
│       │   └── Book.java               <- SRP: hanya menyimpan data buku
│       ├── notification/
│       │   ├── NotificationService.java <- DIP: abstraksi notifikasi
│       │   ├── EmailNotification.java   <- DIP: implementasi email
│       │   └── SMSNotification.java     <- DIP: implementasi SMS
│       ├── printer/
│       │   └── LibraryPrinter.java     <- SRP: hanya menampilkan data
│       ├── repository/
│       │   └── BookRepository.java     <- SRP: hanya menyimpan koleksi
│       ├── search/
│       │   ├── SearchStrategy.java     <- OCP: interface strategi pencarian
│       │   ├── SearchByTitle.java      <- OCP: ekstensi pencarian judul
│       │   ├── SearchByAuthor.java     <- OCP: ekstensi pencarian penulis
│       │   ├── SearchByGenre.java      <- OCP: ekstensi pencarian genre
│       │   └── BookSearcher.java       <- OCP: konteks yang tidak diubah
│       └── service/
│           └── LibraryService.java     <- DIP: bergantung pada abstraksi
└── bin/                                <- Hasil kompilasi (auto-generated)
```

---

## Cara Kompilasi dan Menjalankan

### Prasyarat
- Java Development Kit (JDK) versi 11 atau lebih baru
- `make` tersedia di terminal (Linux/macOS sudah built-in; Windows gunakan Git Bash atau WSL)

Verifikasi instalasi JDK:
```bash
java -version
javac -version
```

### Menggunakan Makefile (Direkomendasikan)

```bash
# Kompilasi sekaligus jalankan program
make

# Hanya kompilasi
make compile

# Hanya jalankan (pastikan sudah dikompilasi)
make run

# Hapus hasil kompilasi
make clean

# Tampilkan daftar semua file sumber
make list
```

### Tanpa Makefile (Manual)

```bash
# 1. Buat direktori output
mkdir -p bin

# 2. Kompilasi semua file Java
javac -d bin -sourcepath src $(find src -name "*.java")

# 3. Jalankan program
java -cp bin driver.Driver
```

### Import ke Eclipse IDE

1. Buka Eclipse IDE
2. Pilih **File → Import → General → Existing Projects into Workspace**
3. Klik **Browse**, arahkan ke folder `DigitalLibrarySystem`
4. Klik **Finish**
5. Klik kanan `Driver.java` → **Run As → Java Application**

---

## Penjelasan Prinsip SOLID

### S — Single Responsibility Principle (SRP)

> *"A class should have one, and only one, reason to change."*

**Masalah tanpa SRP:** Jika satu kelas menangani penyimpanan data, logika bisnis, dan tampilan sekaligus, setiap perubahan pada salah satu aspek berisiko merusak aspek lainnya.

**Implementasi dalam program ini:**

| Kelas | Tanggung Jawab Tunggal |
|---|---|
| `Book` | Hanya menyimpan atribut data buku (id, judul, penulis, genre) |
| `BookRepository` | Hanya mengelola koleksi buku (tambah, ambil, cari berdasarkan ID) |
| `LibraryPrinter` | Hanya menangani tampilan/output ke konsol |

**Contoh:**
```
Book.java          → menyimpan data (tidak tahu cara cetak, tidak tahu cara simpan ke list)
BookRepository.java → menyimpan ke list (tidak tahu cara cetak, tidak tahu atribut buku)
LibraryPrinter.java → mencetak ke konsol (tidak tahu cara simpan, tidak tahu logika bisnis)
```

Dengan pemisahan ini, jika format tampilan berubah (misal dari teks biasa ke HTML), hanya `LibraryPrinter` yang perlu diubah, tanpa menyentuh `Book` atau `BookRepository`.

---

### O — Open-Closed Principle (OCP)

> *"Software entities should be open for extension, but closed for modification."*

**Masalah tanpa OCP:** Jika menambah fitur pencarian baru mengharuskan kita memodifikasi kelas yang sudah ada, risiko memunculkan bug pada fitur lama sangat tinggi.

**Implementasi dalam program ini:**

```
SearchStrategy (interface)
    ├── SearchByTitle    ← ekstensi baru, tanpa ubah BookSearcher
    ├── SearchByAuthor   ← ekstensi baru, tanpa ubah BookSearcher
    └── SearchByGenre    ← ekstensi baru, tanpa ubah BookSearcher

BookSearcher             ← tidak pernah dimodifikasi
```

`BookSearcher` hanya mengenal abstraksi `SearchStrategy`. Untuk menambah pencarian berdasarkan tahun terbit misalnya, cukup buat kelas `SearchByYear implements SearchStrategy` baru — `BookSearcher` tidak perlu disentuh sama sekali.

**Contoh penggunaan:**
```java
BookSearcher searcher = new BookSearcher(new SearchByTitle());
searcher.search(books, "Clean");         // cari berdasarkan judul

searcher.setStrategy(new SearchByAuthor());
searcher.search(books, "Robert");        // ganti strategi, tanpa ubah BookSearcher
```

---

### L — Liskov Substitution Principle (LSP)

> *"Objects of a subclass should be substitutable for objects of the superclass without altering the correctness of the program."*

**Masalah tanpa LSP:** Jika subclass berperilaku berbeda dari kontrak yang dijanjikan superclass, kode yang menggunakan superclass akan mengalami hasil tak terduga saat subclass dimasukkan.

**Implementasi dalam program ini:**

```
LibraryItem (abstract)
    ├── PhysicalBook   → getItemInfo() ✓  getItemType() ✓
    └── EBook          → getItemInfo() ✓  getItemType() ✓
```

Dalam `Driver.java`, array `LibraryItem[]` menampung baik `PhysicalBook` maupun `EBook`. Pemanggilan `getItemInfo()` dan `getItemType()` pada keduanya berjalan benar tanpa perlu instanceof — membuktikan bahwa subclass dapat menggantikan superclass.

**Contoh:**
```java
LibraryItem[] items = {
    new PhysicalBook("P001", "Clean Code", "Robert C. Martin"),
    new EBook("E001", "The Pragmatic Programmer", "Andrew Hunt", "pdf")
};

for (LibraryItem item : items) {
    // Bekerja benar untuk SEMUA subclass — inilah LSP
    System.out.println(item.getItemType() + ": " + item.getItemInfo());
}
```

---

### I — Interface Segregation Principle (ISP)

> *"Clients should not be forced to implement interfaces they do not use."*

**Masalah tanpa ISP:** Jika satu interface `LibraryItemActions` berisi `borrow()`, `returnItem()`, dan `download()` sekaligus, maka `EBook` terpaksa mengimplementasikan `borrow()` dan `returnItem()` meski tidak relevan — menghasilkan implementasi kosong atau melempar exception.

**Implementasi dalam program ini:**

```
Borrowable    → borrow(), isAvailable()
Returnable    → returnItem()
Downloadable  → download(), getFormat()

PhysicalBook implements Borrowable, Returnable   (tidak implement Downloadable)
EBook        implements Downloadable             (tidak implement Borrowable, Returnable)
```

Setiap kelas hanya mengimplementasikan interface yang benar-benar relevan dengan sifatnya. Tidak ada method kosong atau `UnsupportedOperationException` yang terpaksa ditulis.

**Ilustrasi perbedaan dengan dan tanpa ISP:**

```
Tanpa ISP (BAD):
EBook implements BigLibraryInterface {
    void borrow()      { /* tidak masuk akal untuk EBook! */ }
    void returnItem()  { /* tidak masuk akal untuk EBook! */ }
    void download()    { System.out.println("..."); }  // hanya ini yang relevan
}

Dengan ISP (GOOD):
EBook implements Downloadable {
    void download()    { System.out.println("..."); }  // hanya yang relevan
}
```

---

### D — Dependency Inversion Principle (DIP)

> *"High-level modules should not depend on low-level modules. Both should depend on abstractions."*

**Masalah tanpa DIP:** Jika `LibraryService` langsung membuat `new EmailNotification()` di dalamnya, mengganti ke SMS mengharuskan modifikasi pada `LibraryService` — melanggar OCP sekaligus DIP.

**Implementasi dalam program ini:**

```
NotificationService (interface / abstraksi)
    ├── EmailNotification   ← implementasi konkret
    └── SMSNotification     ← implementasi konkret

LibraryService bergantung pada NotificationService (BUKAN pada EmailNotification/SMSNotification)
```

`LibraryService` menerima `NotificationService` melalui constructor (dependency injection). Dengan demikian, penggantian metode notifikasi dilakukan dari luar — `LibraryService` tidak perlu diubah sama sekali.

**Contoh:**
```java
// Gunakan Email — LibraryService tidak berubah
LibraryService service1 = new LibraryService(new EmailNotification());
service1.borrowItem(book, "Budi");

// Ganti ke SMS — LibraryService tetap tidak berubah
LibraryService service2 = new LibraryService(new SMSNotification());
service2.borrowItem(book, "Sari");
```

---

## Alur Program Interaktif

Program berjalan secara interaktif. Saat dijalankan, user akan diminta memasukkan nama terlebih dahulu, lalu disajikan menu utama yang bisa dipilih berulang kali hingga memilih keluar.

```
============================================================
          DIGITAL LIBRARY SYSTEM
     Penerapan Prinsip SOLID -- Praktikum PBO
          Institut Teknologi Del
============================================================

  Masukkan nama Anda: Budi Santoso
  Selamat datang, Budi Santoso!

============================================================
  Member    : Budi Santoso
  Notifikasi: Email
============================================================
  MENU UTAMA
  [1] Lihat Katalog Buku              (SRP)
  [2] Cari Buku                       (SRP + OCP)
  [3] Lihat Koleksi Item Perpustakaan (LSP)
  [4] Pinjam Buku Fisik               (ISP + DIP)
  [5] Kembalikan Buku Fisik           (ISP + DIP)
  [6] Unduh E-Book                    (ISP + DIP)
  [7] Pengaturan Notifikasi           (DIP)
  [8] Ganti Member
  [0] Keluar
------------------------------------------------------------
Masukkan pilihan: _
```

Contoh sesi — pinjam buku lalu ganti notifikasi ke SMS:

```
Masukkan pilihan: 4
------------------------------------------------------------
  [ISP + DIP] PINJAM BUKU FISIK
  Hanya item Borrowable yang dapat dipinjam
------------------------------------------------------------
  ID       Judul                        Penulis              Status
  --------------------------------------------------------------------
  P001     Clean Code                   Robert C. Martin     Tersedia
  P002     Design Patterns              Gang of Four         Tersedia
  ...

  Masukkan ID buku yang ingin dipinjam (contoh: P001): P001
  Memproses peminjaman untuk: Budi Santoso
  Buku fisik 'Clean Code' berhasil dipinjam oleh Budi Santoso
  [EMAIL] Kepada: Budi Santoso | Pesan: Anda berhasil meminjam: 'Clean Code'

Masukkan pilihan: 7
  Pilih metode notifikasi:
  [1] Email Notification
  [2] SMS Notification
  Pilihan: 2
  [OK] Notifikasi diubah ke: SMS
  (LibraryService tidak diubah -- hanya abstraksi yang di-inject ulang)

Masukkan pilihan: 4
  ...
  Masukkan ID buku yang ingin dipinjam: P002
  Buku fisik 'Design Patterns' berhasil dipinjam oleh Budi Santoso
  [SMS]   Kepada: Budi Santoso | Pesan: Anda berhasil meminjam: 'Design Patterns'
```

---

## Referensi

- Robert C. Martin. *Design Principles and Design Patterns*. objectmentor.com. 2000.
- Mario Simaremare, S.Kom., M.Sc. *SOLID Principles: An Introduction*. Modul Pemrograman Berorientasi Objek. Institut Teknologi Del.
- Oracle. *Java Code Conventions*. https://www.oracle.com/java/technologies/javase/codeconventions-contents.html
