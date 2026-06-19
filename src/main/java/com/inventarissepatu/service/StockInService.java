package com.inventarissepatu.service;

import com.inventarissepatu.entity.StockIn;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StockInService {
    Page<StockIn> findAll(Pageable pageable);
    StockIn save(StockIn stockIn);
    void deleteById(Long id);
}
