package com.inventarissepatu.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardSummary {
    private long totalProducts;
    private long totalCategories;
    private long totalSuppliers;
    private long totalStock;
    private long stockInToday;
    private long stockOutToday;
    private String[] chartLabels;
    private long[] stockInSeries;
    private long[] stockOutSeries;
}
