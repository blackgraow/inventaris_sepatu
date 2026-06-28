package com.inventarissepatu.service.impl;

import com.inventarissepatu.entity.StockIn;
import com.inventarissepatu.repository.StockInRepository;
import com.inventarissepatu.service.ProductService;
import com.inventarissepatu.service.StockInService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StockInServiceImpl implements StockInService {

    private final StockInRepository stockInRepository;
    private final ProductService productService;

    @Override
    public Page<StockIn> findAll(Pageable pageable) {
        return stockInRepository.findAll(pageable);
    }

    @Override
    @Transactional
    public StockIn save(StockIn stockIn) {
        if (stockIn.getProduct() == null || stockIn.getProduct().getId() == null) {
            throw new IllegalArgumentException("Produk wajib dipilih");
        }
        if (stockIn.getJumlah() == null || stockIn.getJumlah() <= 0) {
            throw new IllegalArgumentException("Jumlah barang masuk harus lebih dari 0");
        }

        StockIn saved = stockInRepository.save(stockIn);
        productService.increaseStock(stockIn.getProduct().getId(), stockIn.getJumlah());
        return saved;
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        StockIn stockIn = stockInRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Transaksi masuk tidak ditemukan"));
        productService.decreaseStock(stockIn.getProduct().getId(), stockIn.getJumlah());
        stockInRepository.deleteById(id);
    }
}
