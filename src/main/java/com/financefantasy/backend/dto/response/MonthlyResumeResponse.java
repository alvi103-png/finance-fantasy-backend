package com.financefantasy.backend.dto.response;

import com.financefantasy.backend.entity.enums.Category;

import java.math.BigDecimal;
import java.util.Map;

public record MonthlyResumeResponse(
        BigDecimal totalIngresos,
        BigDecimal totalGastos,
        BigDecimal balance,
        Map<Category, BigDecimal> gastosPorCategoria
) {
}
