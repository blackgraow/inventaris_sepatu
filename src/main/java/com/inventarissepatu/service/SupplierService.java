package com.inventarissepatu.service;

import com.inventarissepatu.entity.Supplier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SupplierService {
    Page<Supplier> findAll(Pageable pageable);
    Page<Supplier> search(String keyword, Pageable pageable);
    Supplier findById(Long id);
    Supplier save(Supplier supplier);
    void deleteById(Long id);
}
