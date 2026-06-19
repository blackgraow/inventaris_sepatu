package com.inventarissepatu.service.impl;

import com.inventarissepatu.entity.Category;
import com.inventarissepatu.entity.Product;
import com.inventarissepatu.entity.Supplier;
import com.inventarissepatu.repository.CategoryRepository;
import com.inventarissepatu.repository.ProductRepository;
import com.inventarissepatu.repository.SupplierRepository;
import com.inventarissepatu.service.ProductService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final SupplierRepository supplierRepository;

    @Override
    public Page<Product> findAll(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    @Override
    public Page<Product> search(String keyword, Pageable pageable) {
        return productRepository.searchProducts(keyword, pageable);
    }

    @Override
    public Page<Product> filter(String keyword, Long categoryId, Long supplierId, String merk, Integer lowStock, Pageable pageable) {
        return productRepository.filterProducts(keyword, categoryId, supplierId, merk, lowStock, pageable);
    }

    @Override
    public Page<Product> filterByCategory(Long categoryId, Pageable pageable) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new EntityNotFoundException("Kategori tidak ditemukan"));
        return productRepository.findByCategory(category, pageable);
    }

    @Override
    public Page<Product> filterBySupplier(Long supplierId, Pageable pageable) {
        Supplier supplier = supplierRepository.findById(supplierId)
                .orElseThrow(() -> new EntityNotFoundException("Supplier tidak ditemukan"));
        return productRepository.findBySupplier(supplier, pageable);
    }

    @Override
    public Page<Product> filterByMerk(String merk, Pageable pageable) {
        return productRepository.findByMerkContainingIgnoreCase(merk, pageable);
    }

    @Override
    public Page<Product> filterLowStock(Integer threshold, Pageable pageable) {
        return productRepository.findByStokLessThanEqual(threshold == null ? 5 : threshold, pageable);
    }

    @Override
    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produk tidak ditemukan"));
    }

    @Override
    public Product save(Product product) {
        return productRepository.save(product);
    }

    @Override
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public void increaseStock(Long productId, int quantity) {
        Product product = findById(productId);
        product.setStok(product.getStok() + quantity);
        productRepository.save(product);
    }

    @Override
    public void decreaseStock(Long productId, int quantity) {
        Product product = findById(productId);
        if (product.getStok() - quantity < 0) {
            throw new IllegalStateException("Stok tidak mencukupi");
        }
        product.setStok(product.getStok() - quantity);
        productRepository.save(product);
    }
}
