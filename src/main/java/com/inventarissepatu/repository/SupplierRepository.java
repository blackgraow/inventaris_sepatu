package com.inventarissepatu.repository;

import com.inventarissepatu.entity.Supplier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    Page<Supplier> findByNamaSupplierContainingIgnoreCase(String keyword, Pageable pageable);
    Page<Supplier> findByNamaSupplierContainingIgnoreCaseAndEmailContainingIgnoreCase(String keyword, String email, Pageable pageable);
}
