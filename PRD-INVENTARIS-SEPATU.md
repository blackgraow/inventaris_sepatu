# PRD Lengkap - Aplikasi Inventaris Sepatu Berbasis Web

## 1. Latar Belakang

Toko sepatu membutuhkan sistem pengelolaan inventaris yang cepat, akurat, dan terstruktur agar proses stok, pemasukan barang, pengeluaran barang, serta pelaporan dapat dilakukan secara efisien. Saat ini, pengelolaan inventaris sering dilakukan secara manual, sehingga rentan terhadap:

- kesalahan pencatatan stok,
- keterlambatan update data,
- sulitnya mencari data produk atau supplier,
- tidak adanya laporan real-time,
- kurangnya kontrol atas barang masuk dan keluar.

Aplikasi web ini dirancang untuk membantu admin mengelola seluruh kegiatan inventaris sepatu secara terpusat menggunakan teknologi Java 21, Spring Boot 3, MySQL 8, Thymeleaf, dan Bootstrap 5.

---

## 2. Tujuan Sistem

Tujuan utama sistem ini adalah:

1. Mempermudah pengelolaan data produk, kategori, supplier, barang masuk, dan barang keluar.
2. Menyediakan fitur login admin yang aman untuk akses ke sistem.
3. Menyediakan dashboard yang menampilkan ringkasan inventaris secara cepat.
4. Meningkatkan akurasi stok barang melalui pencatatan transaksi yang terintegrasi.
5. Memudahkan proses pencarian, filter, sorting, dan pelaporan data.
6. Menyediakan basis data MySQL yang stabil untuk penyimpanan data jangka panjang.

---

## 3. Functional Requirement

### 3.1 Login Admin
- Sistem menyediakan fitur login untuk admin.
- Sistem memvalidasi username dan password.
- Sistem menggunakan session management untuk menjaga keamanan akses.
- Sistem menyediakan fitur logout.

### 3.2 Dashboard
- Sistem menampilkan ringkasan data utama, seperti:
  - total produk,
  - total kategori,
  - total supplier,
  - total stok,
  - barang hampir habis,
  - barang masuk hari ini,
  - barang keluar hari ini.
- Sistem menampilkan grafik statistik barang masuk dan barang keluar.

### 3.3 Manajemen Kategori
- Admin dapat menambah kategori baru.
- Admin dapat melihat daftar kategori.
- Admin dapat mengubah data kategori.
- Admin dapat menghapus kategori.
- Admin dapat melihat detail kategori.

### 3.4 Manajemen Supplier
- Admin dapat menambah supplier.
- Admin dapat melihat daftar supplier.
- Admin dapat mengubah data supplier.
- Admin dapat menghapus supplier.
- Admin dapat melihat detail supplier.

### 3.5 Manajemen Produk
- Admin dapat menambah produk sepatu.
- Admin dapat mengubah data produk.
- Admin dapat menghapus produk.
- Admin dapat melihat detail produk.
- Produk memiliki data:
  - kode produk,
  - nama sepatu,
  - merk,
  - ukuran,
  - warna,
  - harga beli,
  - harga jual,
  - stok,
  - gambar,
  - kategori,
  - supplier.
- Sistem mendukung upload gambar produk.
- Sistem memastikan kode produk unik.
- Sistem melakukan validasi agar harga dan stok tidak negatif.

### 3.6 Manajemen Barang Masuk
- Admin dapat mencatat barang masuk.
- Sistem menghubungkan barang masuk dengan produk.
- Saat transaksi dibuat, stok produk otomatis bertambah sesuai jumlah barang masuk.
- Admin dapat melihat riwayat barang masuk.

### 3.7 Manajemen Barang Keluar
- Admin dapat mencatat barang keluar.
- Sistem menghubungkan barang keluar dengan produk.
- Saat transaksi dibuat, stok produk otomatis berkurang sesuai jumlah barang keluar.
- Sistem mencegah stok menjadi negatif.
- Jika stok tidak mencukupi, sistem menampilkan pesan error.

### 3.8 Search
- Sistem memungkinkan pencarian produk berdasarkan:
  - kode produk,
  - nama sepatu,
  - merk,
  - kategori.

### 3.9 Filter
- Sistem memungkinkan filter produk berdasarkan:
  - kategori,
  - supplier,
  - merk,
  - stok rendah.

### 3.10 Sorting
- Sistem memungkinkan sorting produk berdasarkan:
  - nama A-Z,
  - nama Z-A,
  - harga termurah,
  - harga termahal,
  - stok terendah,
  - stok tertinggi.

### 3.11 Laporan
- Sistem menyediakan laporan inventaris berdasarkan data produk, barang masuk, dan barang keluar.
- Laporan dapat digunakan untuk evaluasi stok, transaksi, dan performa penjualan.

---

## 4. Non Functional Requirement

### 4.1 Kinerja
- Sistem mampu menangani sejumlah data produk dan transaksi dalam skala usaha kecil hingga menengah.
- Respons halaman harus cepat dan stabil saat digunakan secara bersamaan oleh admin.

### 4.2 Keamanan
- Akses halaman admin dilindungi oleh autentikasi.
- Password disimpan dengan mekanisme hashing yang aman.
- Session management diterapkan untuk mencegah akses tanpa izin.

### 4.3 Keandalan
- Data harus tersimpan secara konsisten di MySQL.
- Transaksi stok harus diproses dengan benar agar tidak terjadi inkonsistensi data.

### 4.4 Ketersediaan
- Sistem harus dapat dijalankan pada server lokal maupun server produksi dengan lingkungan Java dan MySQL yang sesuai.

### 4.5 Kemudahan Penggunaan
- Antarmuka menggunakan Thymeleaf dan Bootstrap 5 agar mudah dipahami dan responsif.
- Navigasi menu harus sederhana dan jelas.

### 4.6 Maintainability
- Kode harus terstruktur berdasarkan layer (controller, service, repository, entity).
- Sistem dapat dikembangkan lebih lanjut untuk modul laporan, user role, atau integrasi API.

### 4.7 Portabilitas
- Sistem dapat dijalankan pada sistem operasi Windows, Linux, atau macOS dengan Java 21 dan MySQL 8.

---

## 5. User Flow

### Flow Login Admin
1. Admin membuka halaman login.
2. Admin memasukkan username dan password.
3. Sistem memvalidasi kredensial.
4. Jika valid, admin diarahkan ke dashboard.
5. Jika tidak valid, sistem menampilkan pesan error.

### Flow Pengelolaan Produk
1. Admin masuk ke menu Produk.
2. Admin memilih tombol Tambah Produk.
3. Admin mengisi data produk dan mengunggah gambar.
4. Sistem memvalidasi data.
5. Sistem menyimpan data ke database.
6. Admin dapat melihat, mengedit, atau menghapus produk.

### Flow Barang Masuk / Keluar
1. Admin membuka menu transaksi.
2. Admin memilih jenis transaksi (masuk/keluar).
3. Admin memilih produk, tanggal, jumlah, dan keterangan.
4. Sistem memvalidasi stok.
5. Sistem menyimpan transaksi dan memperbarui stok.
6. Sistem menampilkan notifikasi hasil transaksi.

### Flow Laporan
1. Admin membuka menu Laporan.
2. Admin memilih rentang data atau jenis laporan.
3. Sistem menampilkan hasil laporan.
4. Admin dapat mengekspor atau melihat ringkasan data.

---

## 6. Use Case

### Use Case 1: Login Admin
- Actor: Admin
- Tujuan: Mengakses sistem.
- Main Flow:
  1. Admin memasukkan username dan password.
  2. Sistem memvalidasi kredensial.
  3. Sistem mengizinkan akses ke dashboard.

### Use Case 2: Mengelola Kategori
- Actor: Admin
- Tujuan: Menambah, mengubah, menghapus, dan melihat kategori.

### Use Case 3: Mengelola Supplier
- Actor: Admin
- Tujuan: Menambah, mengubah, menghapus, dan melihat supplier.

### Use Case 4: Mengelola Produk
- Actor: Admin
- Tujuan: Menambah, mengubah, menghapus, melihat detail, mencari, memfilter, dan mengurutkan produk.

### Use Case 5: Mencatat Barang Masuk
- Actor: Admin
- Tujuan: Menambah stok produk berdasarkan transaksi masuk.

### Use Case 6: Mencatat Barang Keluar
- Actor: Admin
- Tujuan: Mengurangi stok produk berdasarkan transaksi keluar.

### Use Case 7: Melihat Dashboard
- Actor: Admin
- Tujuan: Melihat ringkasan inventaris dan statistik.

### Use Case 8: Melihat Laporan
- Actor: Admin
- Tujuan: Mengetahui status stok, transaksi, dan performa inventaris.

---

## 7. Acceptance Criteria

### Login
- Admin dapat login menggunakan username dan password yang valid.
- Sistem menolak login jika kredensial salah.
- Admin dapat logout dengan aman.

### Dashboard
- Dashboard menampilkan total produk, total kategori, total supplier, total stok, dan transaksi hari ini.
- Grafik barang masuk dan barang keluar dapat dilihat dengan benar.

### Kategori
- Admin dapat menambahkan, mengubah, dan menghapus kategori.
- Data kategori tersimpan di database MySQL.

### Supplier
- Admin dapat menambahkan, mengubah, dan menghapus supplier.
- Semua data supplier tersimpan dan dapat ditampilkan kembali.

### Produk
- Admin dapat menambahkan produk dengan validasi kode unik, harga tidak negatif, dan stok tidak negatif.
- Produk yang tersimpan dapat dilihat, diedit, dan dihapus.
- Gambar produk dapat diupload dan ditampilkan.

### Barang Masuk
- Saat barang masuk dicatat, stok produk bertambah sesuai jumlah transaksi.
- Data transaksi tersimpan dengan benar di database.

### Barang Keluar
- Saat barang keluar dicatat, stok produk berkurang sesuai jumlah transaksi.
- Sistem menolak transaksi jika stok kurang dari jumlah yang dikeluarkan.

### Search, Filter, Sorting
- Admin dapat mencari produk berdasarkan kode, nama, merk, dan kategori.
- Admin dapat memfilter produk berdasarkan kategori, supplier, merk, dan stok rendah.
- Admin dapat mengurutkan data sesuai kriteria yang dipilih.

### Laporan
- Laporan dapat diakses dari sistem dan menampilkan data inventaris yang sesuai.
- Informasi laporan konsisten dengan data transaksi dan stok yang tersimpan.

---

## Ringkasan

PRD ini menjadi acuan utama dalam pembangunan aplikasi Inventaris Sepatu berbasis web. Sistem ini diharapkan mampu membantu admin mengelola inventaris secara efektif, aman, dan terstruktur dengan dukungan database MySQL serta antarmuka modern berbasis Thymeleaf dan Bootstrap 5.
