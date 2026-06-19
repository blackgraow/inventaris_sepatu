package com.inventarissepatu.service;

import com.inventarissepatu.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductService {
    Page<Product> findAll(Pageable pageable);
    Page<Product> search(String keyword, Pageable pageable);
    Page<Product> filter(String keyword, Long categoryId, Long supplierId, String merk, Integer lowStock, Pageable pageable);
    Page<Product> filterByCategory(Long categoryId, Pageable pageable);
    Page<Product> filterBySupplier(Long supplierId, Pageable pageable);
    Page<Product> filterByMerk(String merk, Pageable pageable);
    Page<Product> filterLowStock(Integer threshold, Pageable pageable);
    Product findById(Long id);
    Product save(Product product);
    void deleteById(Long id);
    void increaseStock(Long productId, int quantity);
    void decreaseStock(Long productId, int quantity);
}
