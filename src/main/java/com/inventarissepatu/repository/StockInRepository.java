package com.inventarissepatu.repository;

import com.inventarissepatu.entity.Product;
import com.inventarissepatu.entity.StockIn;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface StockInRepository extends JpaRepository<StockIn, Long> {
    @EntityGraph(attributePaths = "product")
    Page<StockIn> findAll(Pageable pageable);

    @EntityGraph(attributePaths = "product")
    Page<StockIn> findByProduct(Product product, Pageable pageable);
    Page<StockIn> findByTanggalBetween(LocalDate startDate, LocalDate endDate, Pageable pageable);
}
