package com.inventarissepatu.service.impl;

import com.inventarissepatu.dto.DashboardSummary;
import com.inventarissepatu.entity.Product;
import com.inventarissepatu.repository.CategoryRepository;
import com.inventarissepatu.repository.ProductRepository;
import com.inventarissepatu.repository.StockInRepository;
import com.inventarissepatu.repository.StockOutRepository;
import com.inventarissepatu.repository.SupplierRepository;
import com.inventarissepatu.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final SupplierRepository supplierRepository;
    private final StockInRepository stockInRepository;
    private final StockOutRepository stockOutRepository;

    @Override
    public DashboardSummary getSummary() {
        List<Product> products = productRepository.findAll();

        long totalProducts = products.size();
        long totalCategories = categoryRepository.count();
        long totalSuppliers = supplierRepository.count();
        long totalStock = products.stream().mapToLong(Product::getStok).sum();

        LocalDate today = LocalDate.now();
        long stockInToday = stockInRepository.findByTanggalBetween(today, today, Pageable.unpaged()).getTotalElements();
        long stockOutToday = stockOutRepository.findByTanggalBetween(today, today, Pageable.unpaged()).getTotalElements();

        List<String> labels = new ArrayList<>();
        List<Long> stockInSeries = new ArrayList<>();
        List<Long> stockOutSeries = new ArrayList<>();

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MMM");
        for (int i = 5; i >= 0; i--) {
            YearMonth month = YearMonth.now().minusMonths(i);
            LocalDate start = month.atDay(1);
            LocalDate end = month.atEndOfMonth();

            labels.add(month.format(fmt));
            stockInSeries.add(stockInRepository.findByTanggalBetween(start, end, Pageable.unpaged()).getTotalElements());
            stockOutSeries.add(stockOutRepository.findByTanggalBetween(start, end, Pageable.unpaged()).getTotalElements());
        }

        return DashboardSummary.builder()
                .totalProducts(totalProducts)
                .totalCategories(totalCategories)
                .totalSuppliers(totalSuppliers)
                .totalStock(totalStock)
                .stockInToday(stockInToday)
                .stockOutToday(stockOutToday)
                .chartLabels(labels.toArray(new String[0]))
                .stockInSeries(stockInSeries.stream().mapToLong(Long::longValue).toArray())
                .stockOutSeries(stockOutSeries.stream().mapToLong(Long::longValue).toArray())
                .build();
    }
}
