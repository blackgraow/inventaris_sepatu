package com.inventarissepatu.service;

import com.inventarissepatu.entity.Category;
import com.inventarissepatu.entity.Product;
import com.inventarissepatu.entity.StockIn;
import com.inventarissepatu.entity.StockOut;
import com.inventarissepatu.entity.Supplier;
import com.inventarissepatu.repository.CategoryRepository;
import com.inventarissepatu.repository.ProductRepository;
import com.inventarissepatu.repository.StockInRepository;
import com.inventarissepatu.repository.StockOutRepository;
import com.inventarissepatu.repository.SupplierRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@ActiveProfiles("test")
class StockTransactionServiceTest {

    @Autowired
    private StockInService stockInService;

    @Autowired
    private StockOutService stockOutService;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private StockInRepository stockInRepository;

    @Autowired
    private StockOutRepository stockOutRepository;

    @Test
    void stockInSave_shouldPersistTransactionAndIncreaseProductStock() {
        Product product = saveProduct("SPT-IN", 10);
        StockIn stockIn = new StockIn();
        stockIn.setTanggal(LocalDate.now());
        stockIn.setProduct(productReference(product.getId()));
        stockIn.setJumlah(5);
        stockIn.setKeterangan("Restock test");

        StockIn saved = stockInService.save(stockIn);

        assertThat(saved.getId()).isNotNull();
        assertThat(stockInRepository.findById(saved.getId())).isPresent();
        assertThat(productRepository.findById(product.getId()).orElseThrow().getStok()).isEqualTo(15);
    }

    @Test
    void stockOutSave_shouldPersistTransactionAndDecreaseProductStock() {
        Product product = saveProduct("SPT-OUT", 10);
        StockOut stockOut = new StockOut();
        stockOut.setTanggal(LocalDate.now());
        stockOut.setProduct(productReference(product.getId()));
        stockOut.setJumlah(4);
        stockOut.setKeterangan("Sale test");

        StockOut saved = stockOutService.save(stockOut);

        assertThat(saved.getId()).isNotNull();
        assertThat(stockOutRepository.findById(saved.getId())).isPresent();
        assertThat(productRepository.findById(product.getId()).orElseThrow().getStok()).isEqualTo(6);
    }

    @Test
    void stockOutSave_shouldRollbackTransactionWhenStockIsInsufficient() {
        Product product = saveProduct("SPT-LOW", 2);
        StockOut stockOut = new StockOut();
        stockOut.setTanggal(LocalDate.now());
        stockOut.setProduct(productReference(product.getId()));
        stockOut.setJumlah(3);

        assertThatThrownBy(() -> stockOutService.save(stockOut))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Stok tidak mencukupi");

        assertThat(stockOutRepository.findByProduct(product, org.springframework.data.domain.Pageable.unpaged()).getTotalElements()).isZero();
        assertThat(productRepository.findById(product.getId()).orElseThrow().getStok()).isEqualTo(2);
    }

    private Product saveProduct(String kodeProduk, int stok) {
        Category category = categoryRepository.save(new Category(null, "Category " + kodeProduk, "Test", null, null, null));
        Supplier supplier = supplierRepository.save(new Supplier(null, "Supplier " + kodeProduk, "Alamat", "021", kodeProduk.toLowerCase() + "@example.com", null, null, null));
        return productRepository.save(new Product(
                null,
                kodeProduk,
                "Sepatu " + kodeProduk,
                "Nike",
                "40",
                "Hitam",
                BigDecimal.valueOf(100000),
                BigDecimal.valueOf(150000),
                stok,
                "/images/products/default.jpg",
                category,
                supplier,
                null,
                null
        ));
    }

    private Product productReference(Long productId) {
        Product product = new Product();
        product.setId(productId);
        return product;
    }
}
