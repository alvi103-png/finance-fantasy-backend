package com.financefantasy.backend.dto.response;

import com.financefantasy.backend.entity.enums.Category;
import com.financefantasy.backend.entity.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionResponse(
        Long id,
        BigDecimal amount,
        TransactionType type,
        Category category,
        String categoryLabel,
        LocalDate date,
        String description
) {
}
