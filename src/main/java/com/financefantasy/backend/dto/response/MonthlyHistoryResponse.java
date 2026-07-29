package com.financefantasy.backend.dto.response;

import com.financefantasy.backend.entity.enums.Category;

import java.math.BigDecimal;
import java.util.Map;

public record MonthlyHistoryResponse(
        int year,
        int month,
        BigDecimal totalIngresos,
        BigDecimal totalGastos,
        BigDecimal balance,
        Map<Category, BigDecimal> gastosPorCategoria
) {
}
