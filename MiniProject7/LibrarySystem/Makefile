# =============================================================
# Makefile - Digital Library System
# Praktikum Pemrograman Berorientasi Objek
# Institut Teknologi Del
# =============================================================

# Variabel konfigurasi
SRC_DIR   = src
BIN_DIR   = bin
MAIN      = driver.Driver
JAVAC     = javac
JAVA      = java
SOURCES   = $(shell find $(SRC_DIR) -name "*.java")

# Target default: compile lalu run
all: compile run

# Membuat direktori bin dan mengompilasi semua file .java
compile:
	@echo "=============================================="
	@echo " Compiling Digital Library System..."
	@echo "=============================================="
	@mkdir -p $(BIN_DIR)
	$(JAVAC) -d $(BIN_DIR) -sourcepath $(SRC_DIR) $(SOURCES)
	@echo " Compile berhasil!"
	@echo ""

# Menjalankan program
run:
	@echo "=============================================="
	@echo " Running Digital Library System..."
	@echo "=============================================="
	$(JAVA) -cp $(BIN_DIR) $(MAIN)

# Menghapus semua hasil kompilasi
clean:
	@echo "Membersihkan direktori bin..."
	@rm -rf $(BIN_DIR)
	@echo "Selesai."

# Menampilkan daftar semua file sumber
list:
	@echo "=== Daftar File Sumber ==="
	@find $(SRC_DIR) -name "*.java" | sort

.PHONY: all compile run clean list
