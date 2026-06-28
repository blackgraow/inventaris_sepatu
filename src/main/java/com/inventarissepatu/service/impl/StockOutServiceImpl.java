package com.inventarissepatu.service.impl;

import com.inventarissepatu.entity.StockOut;
import com.inventarissepatu.repository.StockOutRepository;
import com.inventarissepatu.service.ProductService;
import com.inventarissepatu.service.StockOutService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StockOutServiceImpl implements StockOutService {

    private final StockOutRepository stockOutRepository;
    private final ProductService productService;

    @Override
    public Page<StockOut> findAll(Pageable pageable) {
        return stockOutRepository.findAll(pageable);
    }

    @Override
    @Transactional
    public StockOut save(StockOut stockOut) {
        if (stockOut.getProduct() == null || stockOut.getProduct().getId() == null) {
            throw new IllegalArgumentException("Produk wajib dipilih");
        }
        if (stockOut.getJumlah() == null || stockOut.getJumlah() <= 0) {
            throw new IllegalArgumentException("Jumlah barang keluar harus lebih dari 0");
        }

        productService.decreaseStock(stockOut.getProduct().getId(), stockOut.getJumlah());
        return stockOutRepository.save(stockOut);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        StockOut stockOut = stockOutRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Transaksi keluar tidak ditemukan"));
        productService.increaseStock(stockOut.getProduct().getId(), stockOut.getJumlah());
        stockOutRepository.deleteById(id);
    }
}
