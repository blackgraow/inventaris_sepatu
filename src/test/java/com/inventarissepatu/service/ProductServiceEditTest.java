package com.inventarissepatu.service;

import com.inventarissepatu.entity.Category;
import com.inventarissepatu.entity.Product;
import com.inventarissepatu.entity.Supplier;
import com.inventarissepatu.repository.CategoryRepository;
import com.inventarissepatu.repository.ProductRepository;
import com.inventarissepatu.repository.SupplierRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class ProductServiceEditTest {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private ProductRepository productRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void findById_should_load_category_and_supplier_for_edit_form() {
        Category category = categoryRepository.save(new Category(null, "Running", "Test", null, null, null));
        Supplier supplier = supplierRepository.save(new Supplier(null, "Supplier Test", "Alamat", "021", "test@example.com", null, null, null));

        Product product = productRepository.save(new Product(
                null,
                "SPT-TEST",
                "Sepatu Test",
                "Nike",
                "40",
                "Hitam",
                BigDecimal.valueOf(100000),
                BigDecimal.valueOf(150000),
                10,
                "/images/products/default.jpg",
                category,
                supplier,
                null,
                null
        ));

        entityManager.clear();

        Product loaded = productService.findById(product.getId());

        assertThat(loaded).isNotNull();
        assertThat(loaded.getCategory()).isNotNull();
        assertThat(loaded.getSupplier()).isNotNull();
        assertThat(entityManager.getEntityManagerFactory().getPersistenceUnitUtil().isLoaded(loaded.getCategory())).isTrue();
        assertThat(entityManager.getEntityManagerFactory().getPersistenceUnitUtil().isLoaded(loaded.getSupplier())).isTrue();
    }
}
