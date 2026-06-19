-- =========================================================
-- MySQL 8 Schema for inventaris_sepatu
-- =========================================================

CREATE DATABASE IF NOT EXISTS inventaris_sepatu
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE inventaris_sepatu;

-- =========================================================
-- TABLE: users
-- =========================================================
CREATE TABLE users (
    id BIGINT NOT NULL AUTO_INCREMENT,
    username VARCHAR(100) NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL DEFAULT 'ADMIN',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_users_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =========================================================
-- TABLE: categories
-- =========================================================
CREATE TABLE categories (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nama_kategori VARCHAR(100) NOT NULL,
    deskripsi TEXT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_categories_nama (nama_kategori)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =========================================================
-- TABLE: suppliers
-- =========================================================
CREATE TABLE suppliers (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nama_supplier VARCHAR(150) NOT NULL,
    alamat TEXT NULL,
    telepon VARCHAR(30) NULL,
    email VARCHAR(150) NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_suppliers_email (email),
    KEY idx_suppliers_nama (nama_supplier)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =========================================================
-- TABLE: products
-- =========================================================
CREATE TABLE products (
    id BIGINT NOT NULL AUTO_INCREMENT,
    kode_produk VARCHAR(100) NOT NULL,
    nama_sepatu VARCHAR(150) NOT NULL,
    merk VARCHAR(100) NOT NULL,
    ukuran INT NOT NULL,
    warna VARCHAR(50) NULL,
    harga_beli DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    harga_jual DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    stok INT NOT NULL DEFAULT 0,
    gambar VARCHAR(255) NULL,
    category_id BIGINT NOT NULL,
    supplier_id BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_products_kode (kode_produk),
    KEY idx_products_nama (nama_sepatu),
    KEY idx_products_merk (merk),
    KEY idx_products_category (category_id),
    KEY idx_products_supplier (supplier_id),
    KEY idx_products_stok (stok),
    CONSTRAINT chk_products_harga_beli_nonneg CHECK (harga_beli >= 0),
    CONSTRAINT chk_products_harga_jual_nonneg CHECK (harga_jual >= 0),
    CONSTRAINT chk_products_stok_nonneg CHECK (stok >= 0),
    CONSTRAINT fk_products_category FOREIGN KEY (category_id)
        REFERENCES categories(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_products_supplier FOREIGN KEY (supplier_id)
        REFERENCES suppliers(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =========================================================
-- TABLE: stock_in
-- =========================================================
CREATE TABLE stock_in (
    id BIGINT NOT NULL AUTO_INCREMENT,
    tanggal DATE NOT NULL,
    product_id BIGINT NOT NULL,
    jumlah INT NOT NULL,
    keterangan VARCHAR(255) NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_stock_in_tanggal (tanggal),
    KEY idx_stock_in_product (product_id),
    CONSTRAINT chk_stock_in_jumlah_positive CHECK (jumlah > 0),
    CONSTRAINT fk_stock_in_product FOREIGN KEY (product_id)
        REFERENCES products(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =========================================================
-- TABLE: stock_out
-- =========================================================
CREATE TABLE stock_out (
    id BIGINT NOT NULL AUTO_INCREMENT,
    tanggal DATE NOT NULL,
    product_id BIGINT NOT NULL,
    jumlah INT NOT NULL,
    keterangan VARCHAR(255) NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_stock_out_tanggal (tanggal),
    KEY idx_stock_out_product (product_id),
    CONSTRAINT chk_stock_out_jumlah_positive CHECK (jumlah > 0),
    CONSTRAINT fk_stock_out_product FOREIGN KEY (product_id)
        REFERENCES products(id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =========================================================
-- OPTIONAL: SAMPLE INDEX FOR SEARCH / FILTER SUPPORT
-- =========================================================
ALTER TABLE products
    ADD FULLTEXT INDEX ft_products_search (nama_sepatu, merk, kode_produk);
