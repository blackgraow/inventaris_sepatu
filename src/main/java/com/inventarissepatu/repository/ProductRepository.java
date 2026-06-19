package com.inventarissepatu.repository;

import com.inventarissepatu.entity.Category;
import com.inventarissepatu.entity.Product;
import com.inventarissepatu.entity.Supplier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @EntityGraph(attributePaths = {"category", "supplier"})
    java.util.Optional<Product> findById(Long id);

    boolean existsByKodeProduk(String kodeProduk);

    @EntityGraph(attributePaths = {"category", "supplier"})
    Page<Product> findAll(Pageable pageable);

    @EntityGraph(attributePaths = {"category", "supplier"})
    @Query("select p from Product p where " +
            "(:keyword is null or :keyword = '' or lower(p.kodeProduk) like lower(concat('%', :keyword, '%')) " +
            "or lower(p.namaSepatu) like lower(concat('%', :keyword, '%')) " +
            "or lower(p.merk) like lower(concat('%', :keyword, '%')) " +
            "or lower(p.category.namaKategori) like lower(concat('%', :keyword, '%'))) " +
            "and (:categoryId is null or p.category.id = :categoryId) " +
            "and (:supplierId is null or p.supplier.id = :supplierId) " +
            "and (:merk is null or :merk = '' or lower(p.merk) like lower(concat('%', :merk, '%'))) " +
            "and (:lowStock is null or p.stok <= :lowStock)")
    Page<Product> filterProducts(@Param("keyword") String keyword,
                                 @Param("categoryId") Long categoryId,
                                 @Param("supplierId") Long supplierId,
                                 @Param("merk") String merk,
                                 @Param("lowStock") Integer lowStock,
                                 Pageable pageable);

    @EntityGraph(attributePaths = {"category", "supplier"})
    @Query("select p from Product p where " +
            "(:keyword is null or :keyword = '' or " +
            "(lower(p.kodeProduk) like lower(concat('%', :keyword, '%')) " +
            "or lower(p.namaSepatu) like lower(concat('%', :keyword, '%')) " +
            "or lower(p.merk) like lower(concat('%', :keyword, '%')) " +
            "or lower(p.category.namaKategori) like lower(concat('%', :keyword, '%'))))")
    Page<Product> searchProducts(@Param("keyword") String keyword, Pageable pageable);

    @EntityGraph(attributePaths = {"category", "supplier"})
    Page<Product> findByCategory(Category category, Pageable pageable);

    @EntityGraph(attributePaths = {"category", "supplier"})
    Page<Product> findBySupplier(Supplier supplier, Pageable pageable);

    @EntityGraph(attributePaths = {"category", "supplier"})
    Page<Product> findByMerkContainingIgnoreCase(String merk, Pageable pageable);

    @EntityGraph(attributePaths = {"category", "supplier"})
    Page<Product> findByStokLessThanEqual(Integer stok, Pageable pageable);
}
