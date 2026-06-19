package com.inventarissepatu.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products", indexes = {
        @Index(name = "idx_product_code", columnList = "kode_produk"),
        @Index(name = "idx_product_name", columnList = "nama_sepatu"),
        @Index(name = "idx_product_merk", columnList = "merk")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Kode produk wajib diisi")
    @Column(name = "kode_produk", nullable = false, unique = true, length = 50)
    private String kodeProduk;

    @NotBlank(message = "Nama sepatu wajib diisi")
    @Column(name = "nama_sepatu", nullable = false, length = 150)
    private String namaSepatu;

    @Column(length = 100)
    private String merk;

    @Column(length = 10)
    private String ukuran;

    @Column(length = 50)
    private String warna;

    @PositiveOrZero(message = "Harga beli tidak boleh negatif")
    @Column(name = "harga_beli", nullable = false, precision = 18, scale = 2)
    private BigDecimal hargaBeli;

    @PositiveOrZero(message = "Harga jual tidak boleh negatif")
    @Column(name = "harga_jual", nullable = false, precision = 18, scale = 2)
    private BigDecimal hargaJual;

    @PositiveOrZero(message = "Stok tidak boleh negatif")
    @Column(nullable = false)
    private Integer stok;

    @Column(length = 255)
    private String gambar;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplier_id", nullable = false)
    private Supplier supplier;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
