package com.inventarissepatu.service;

import com.inventarissepatu.entity.StockOut;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StockOutService {
    Page<StockOut> findAll(Pageable pageable);
    StockOut save(StockOut stockOut);
    void deleteById(Long id);
}
