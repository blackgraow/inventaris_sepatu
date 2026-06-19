# ERD Lengkap - Aplikasi Inventaris Sepatu

## 1. Ringkasan Entitas

Database MySQL yang digunakan untuk aplikasi inventaris sepatu terdiri dari tabel-tabel berikut:

- users
- categories
- suppliers
- products
- stock_in
- stock_out

---

## 2. Struktur Tabel dan Relasi

### Tabel users
Atribut:
- id (PK)
- username
- password
- role
- created_at
- updated_at

Deskripsi:
- Menyimpan akun admin yang dapat login ke sistem.

---

### Tabel categories
Atribut:
- id (PK)
- nama_kategori
- deskripsi
- created_at
- updated_at

Deskripsi:
- Menyimpan daftar kategori sepatu.

---

### Tabel suppliers
Atribut:
- id (PK)
- nama_supplier
- alamat
- telepon
- email
- created_at
- updated_at

Deskripsi:
- Menyimpan data pemasok / supplier.

---

### Tabel products
Atribut:
- id (PK)
- kode_produk (UNIQUE)
- nama_sepatu
- merk
- ukuran
- warna
- harga_beli
- harga_jual
- stok
- gambar
- category_id (FK ke categories.id)
- supplier_id (FK ke suppliers.id)
- created_at
- updated_at

Deskripsi:
- Menyimpan data produk sepatu.
- Setiap produk terhubung ke satu kategori dan satu supplier.

---

### Tabel stock_in
Atribut:
- id (PK)
- tanggal
- product_id (FK ke products.id)
- jumlah
- keterangan
- created_at

Deskripsi:
- Menyimpan transaksi barang masuk.
- Saat transaksi dibuat, stok di products akan bertambah.

---

### Tabel stock_out
Atribut:
- id (PK)
- tanggal
- product_id (FK ke products.id)
- jumlah
- keterangan
- created_at

Deskripsi:
- Menyimpan transaksi barang keluar.
- Saat transaksi dibuat, stok di products akan berkurang.

---

## 3. Cardinality dan Relasi

### Relasi 1: categories -> products
- Kardinalitas: 1 to many
- Satu kategori dapat memiliki banyak produk.
- Banyak produk hanya milik satu kategori.
- FK: products.category_id -> categories.id

### Relasi 2: suppliers -> products
- Kardinalitas: 1 to many
- Satu supplier dapat memasok banyak produk.
- Banyak produk hanya berasal dari satu supplier.
- FK: products.supplier_id -> suppliers.id

### Relasi 3: products -> stock_in
- Kardinalitas: 1 to many
- Satu produk dapat memiliki banyak transaksi barang masuk.
- Setiap transaksi barang masuk hanya terkait satu produk.
- FK: stock_in.product_id -> products.id

### Relasi 4: products -> stock_out
- Kardinalitas: 1 to many
- Satu produk dapat memiliki banyak transaksi barang keluar.
- Setiap transaksi barang keluar hanya terkait satu produk.
- FK: stock_out.product_id -> products.id

### Relasi 5: users -> (tidak langsung terhubung ke tabel lain dalam ERD utama)
- users digunakan sebagai entitas autentikasi admin.
- Tidak memiliki FK ke tabel lain pada skema inti inventaris.

---

## 4. Diagram ERD Teks

```text
+------------------+        +------------------+
| users            |        | categories        |
|------------------|        |------------------|
| PK id            |        | PK id            |
| username         |        | nama_kategori    |
| password         |        | deskripsi        |
| role             |        | created_at       |
| created_at       |        | updated_at       |
| updated_at       |        +------------------+
+------------------+                 |
                                      | 1
                                      | |
                                      | *
+------------------+      +------------------+      +------------------+
| products         |<-----| category_id       |      | suppliers        |
|------------------|      | supplier_id       |      |------------------|
| PK id            |      +------------------+      | PK id            |
| kode_produk      |              |                  | nama_supplier    |
| nama_sepatu      |              | 1                | alamat           |
| merk             |              | *                | telepon          |
| ukuran           |              |                  | email            |
| warna            |              +------------------+  | created_at       |
| harga_beli       |                      |               | updated_at       |
| harga_jual       |                      |               +------------------+
| stok             |                      |                         |
| gambar           |                      |                         | 1
| FK category_id   |                      |                         | |
| FK supplier_id   |                      |                         | *
| created_at       |                      |                         |
| updated_at       |                      |                         |
+------------------+                      |                         |
        |                                 |                         |
        | 1                               |                         |
        | *                               |                         |
        |                                 |                         |
+------------------+                 +------------------+             +------------------+
| stock_in         |                 | stock_out        |             |  (optional)      |
|------------------|                 |------------------|             |  admin reports   |
| PK id            |                 | PK id            |             +------------------+
| tanggal          |                 | tanggal          |
| FK product_id    |                 | FK product_id    |
| jumlah           |                 | jumlah           |
| keterangan       |                 | keterangan       |
| created_at       |                 | created_at       |
+------------------+                 +------------------+
```

---

## 5. Penjelasan Relasi

1. categories (1) -> products (*)
   - Satu kategori memiliki banyak produk.

2. suppliers (1) -> products (*)
   - Satu supplier dapat menyediakan banyak produk.

3. products (1) -> stock_in (*)
   - Satu produk dapat memiliki banyak transaksi barang masuk.

4. products (1) -> stock_out (*)
   - Satu produk dapat memiliki banyak transaksi barang keluar.

---

## 6. Constraint yang Disarankan

- products.kode_produk UNIQUE
- products.harga_beli >= 0
- products.harga_jual >= 0
- products.stok >= 0
- stock_in.jumlah > 0
- stock_out.jumlah > 0
- products.category_id FK ke categories.id
- products.supplier_id FK ke suppliers.id
- stock_in.product_id FK ke products.id
- stock_out.product_id FK ke products.id

---

## 7. Kesimpulan

ERD ini menunjukkan struktur basis data yang normal dan siap digunakan untuk aplikasi inventaris sepatu berbasis Spring Boot + MySQL. Relasi antar tabel mendukung proses:

- manajemen produk,
- pengelompokan kategori,
- data supplier,
- transaksi barang masuk,
- transaksi barang keluar,
- serta laporan stok secara konsisten.
