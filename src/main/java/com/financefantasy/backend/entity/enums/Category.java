package com.financefantasy.backend.entity.enums;

import java.util.Arrays;
import java.util.List;

public enum Category {

    // CATEGORIAS DE GASTOS
    MERCADO("Mercado", TransactionType.GASTO),
    SALIDAS("Salidas", TransactionType.GASTO),
    HOGAR("Hogar", TransactionType.GASTO),
    TRANSPORTE("Transporte", TransactionType.GASTO),
    CUIDADO_PERSONAL("Cuidado Personal", TransactionType.GASTO),
    SHOPPING("Shopping", TransactionType.GASTO),
    OTRO("Otro", TransactionType.GASTO),

    // CATEGORIAS DE INGRESO

    NOMINA("Nómina", TransactionType.INGRESO),
    EXTRAS("Extras", TransactionType.INGRESO);

    private final String displayName;
    private final TransactionType type;

    Category(String displayName, TransactionType type) {
        this.displayName = displayName;
        this.type = type;
    }

    public String getDisplayName() {
        return displayName;
    }

    public TransactionType getType() {
        return type;
    }

    public static List<Category> byType(TransactionType type) {
        return Arrays.stream(values())
                .filter(c -> c.type == type)
                .toList();
    }
}
