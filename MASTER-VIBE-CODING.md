Bertindak sebagai Senior Software Architect, Senior Java Developer, Database Engineer, UI/UX Designer, QA Engineer, dan DevOps Engineer.

Saya ingin membangun aplikasi web Inventaris Sepatu yang siap digunakan menggunakan Java Spring Boot dan MySQL.

=================================================
ATURAN WAJIB
=================================================

Data HARUS tersimpan di MySQL.

DILARANG menggunakan:

- ArrayList sebagai penyimpanan utama
- HashMap sebagai database
- Data hardcode
- Penyimpanan in-memory
- H2 Database

WAJIB menggunakan:

- Java 21
- Spring Boot 3
- Spring Data JPA
- Hibernate
- Spring Security
- MySQL 8
- Maven
- Thymeleaf
- Bootstrap 5

Semua fitur CRUD wajib menggunakan database MySQL.

=================================================
TUJUAN APLIKASI
=================================================

Aplikasi digunakan untuk mengelola inventaris sepatu pada toko.

Admin dapat:

- Login
- Melihat Dashboard
- Mengelola Produk
- Mengelola Kategori
- Mengelola Supplier
- Mengelola Barang Masuk
- Mengelola Barang Keluar
- Melihat Laporan
- Melakukan Search
- Melakukan Filter
- Melakukan Sorting

=================================================
MODUL USER
=================================================

Field:

id
username
password
role
created_at
updated_at

Role:

ADMIN

Fitur:

- Login
- Logout
- Session Management
- BCrypt Password

=================================================
MODUL KATEGORI
=================================================

Field:

id
nama_kategori
deskripsi
created_at
updated_at

Fitur:

- Tambah
- Edit
- Hapus
- Detail
- List

=================================================
MODUL SUPPLIER
=================================================

Field:

id
nama_supplier
alamat
telepon
email
created_at
updated_at

Fitur CRUD lengkap.

=================================================
MODUL PRODUK SEPATU
=================================================

Field:

id
kode_produk
nama_sepatu
merk
ukuran
warna
harga_beli
harga_jual
stok
gambar
kategori_id
supplier_id
created_at
updated_at

Fitur:

- Tambah Produk
- Edit Produk
- Hapus Produk
- Detail Produk
- Upload Gambar
- Search
- Filter
- Sorting
- Pagination

Validasi:

- kode_produk unik
- harga tidak boleh negatif
- stok tidak boleh negatif

=================================================
MODUL BARANG MASUK
=================================================

Field:

id
tanggal
produk_id
jumlah
keterangan
created_at

Ketika transaksi dibuat:

stok = stok + jumlah

=================================================
MODUL BARANG KELUAR
=================================================

Field:

id
tanggal
produk_id
jumlah
keterangan
created_at

Ketika transaksi dibuat:

stok = stok - jumlah

Validasi:

stok tidak boleh minus

Jika stok kurang:

tampilkan error

=================================================
FITUR SEARCH
=================================================

Pencarian berdasarkan:

- kode produk
- nama sepatu
- merk
- kategori

Gunakan Query Method atau JPQL.

=================================================
FITUR FILTER
=================================================

Filter berdasarkan:

- kategori
- supplier
- merk
- stok rendah

=================================================
FITUR SORTING
=================================================

Sorting:

- Nama A-Z
- Nama Z-A
- Harga Termurah
- Harga Termahal
- Stok Terendah
- Stok Tertinggi

Gunakan Spring Pageable dan Sort.

=================================================
FITUR DASHBOARD
=================================================

Tampilkan:

- Total Produk
- Total Kategori
- Total Supplier
- Total Stok
- Barang Hampir Habis
- Barang Masuk Hari Ini
- Barang Keluar Hari Ini

Tambahkan Chart.js:

- Statistik Barang Masuk
- Statistik Barang Keluar

=================================================
DATABASE MYSQL
=================================================

Nama Database:

inventaris_sepatu

Buatkan:

1. ERD
2. Relasi Database
3. SQL Schema Lengkap
4. Foreign Key
5. Index
6. Constraint
7. Dummy Data

=================================================
KONFIGURASI MYSQL
=================================================

Buatkan file:

application.properties

Dengan konfigurasi:

spring.datasource.url=jdbc:mysql://localhost:3306/inventaris_sepatu
spring.datasource.username=root
spring.datasource.password=root

Gunakan konfigurasi JPA terbaik untuk development.

=================================================
STRUKTUR PROJECT
=================================================

Tampilkan struktur project lengkap:

src/main/java/com/inventarissepatu

├── config
├── controller
├── dto
├── entity
├── repository
├── service
├── service/impl
├── security
├── exception
├── util

src/main/resources

├── templates
├── static
│   ├── css
│   ├── js
│   └── images
├── application.properties

=================================================
DEPENDENCY MAVEN
=================================================

Buatkan pom.xml lengkap berisi:

- Spring Web
- Spring Data JPA
- Spring Security
- Thymeleaf
- Validation
- Lombok
- MySQL Driver
- Apache POI
- JasperReports

=================================================
DESAIN UI
=================================================

Tema:

Modern Sneaker Inventory Dashboard

Warna:

- Hitam
- Putih
- Abu-abu
- Biru

Layout:

- Sidebar kiri
- Top Navbar
- Dashboard Cards
- Data Tables
- Modal Form
- Responsive

Gunakan:

- Bootstrap 5
- Bootstrap Icons
- DataTables
- Chart.js

=================================================
DATA AWAL
=================================================

Buatkan Seeder:

10 kategori

20 supplier

100 produk sepatu

Merk:

- Nike
- Adidas
- Puma
- Vans
- Converse
- New Balance
- Asics
- Reebok
- Mizuno
- Skechers

Ukuran:

38 sampai 45

=================================================
TESTING
=================================================

Buatkan:

- Unit Test
- Integration Test
- CRUD Test
- Login Test
- Validasi Stok Test

Menggunakan JUnit 5.

=================================================
DEPLOYMENT
=================================================

Buatkan panduan:

- Localhost
- XAMPP MySQL
- Laragon MySQL
- Docker
- VPS Ubuntu

=================================================
METODE PENGERJAAN
=================================================

Kerjakan secara bertahap.

Tahap 1:
PRD Lengkap

Tahap 2:
ERD Database

Tahap 3:
SQL Schema MySQL

Tahap 4:
Struktur Project

Tahap 5:
pom.xml

Tahap 6:
application.properties

Tahap 7:
Entity

Tahap 8:
Repository

Tahap 9:
Service

Tahap 10:
Security

Tahap 11:
Controller

Tahap 12:
Frontend Thymeleaf

Tahap 13:
Seeder Data

Tahap 14:
Testing

Tahap 15:
Deployment

Jangan melompat ke tahap berikutnya sebelum tahap sebelumnya selesai.

Setiap tahap harus memberikan kode lengkap, penjelasan, dan lokasi file yang harus dibuat.