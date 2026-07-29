package com.financefantasy.backend.repository;

import com.financefantasy.backend.entity.Transaction;
import com.financefantasy.backend.entity.User;
import com.financefantasy.backend.entity.enums.Category;
import com.financefantasy.backend.entity.enums.TransactionType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class TransactionRepositoryTest {

    @Autowired
    private TestEntityManager em;

    @Autowired
    private TransactionRepository repository;

    @Test
    void findByUserId_devuelveSoloLasDelUsuarioCorrecto() {

        User vivi = em.persist(new User(null, "Vivi", "vivi@mail.com", "hash"));
        User otro = em.persist(new User(null, "Otro", "otro@mail.com", "hash"));

        em.persist(new Transaction(null, new BigDecimal("50.00"), TransactionType.GASTO, Category.MERCADO, LocalDate.now(), "Mercado", vivi));
        em.persist(new Transaction(null, new BigDecimal("30.00"), TransactionType.GASTO, Category.TRANSPORTE, LocalDate.now(), "Bus", vivi));
        em.persist(new Transaction(null, new BigDecimal("999.00"), TransactionType.INGRESO, Category.NOMINA, LocalDate.now(), "Sueldo", otro));
        em.flush();

        List<Transaction> result = repository.findByUserId(vivi.getId());

        assertThat(result).hasSize(2);
        assertThat(result).allMatch(t -> t.getUser().getId().equals(vivi.getId()));

    }
}
