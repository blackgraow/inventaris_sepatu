package com.inventarissepatu.repository;

import com.inventarissepatu.entity.Product;
import com.inventarissepatu.entity.StockOut;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface StockOutRepository extends JpaRepository<StockOut, Long> {
    @EntityGraph(attributePaths = "product")
    Page<StockOut> findAll(Pageable pageable);

    @EntityGraph(attributePaths = "product")
    Page<StockOut> findByProduct(Product product, Pageable pageable);
    Page<StockOut> findByTanggalBetween(LocalDate startDate, LocalDate endDate, Pageable pageable);
}
