package com.financefantasy.backend.service;

import com.financefantasy.backend.dto.request.TransactionRequest;
import com.financefantasy.backend.dto.response.TransactionResponse;
import com.financefantasy.backend.entity.Transaction;
import com.financefantasy.backend.entity.User;
import com.financefantasy.backend.entity.enums.Category;
import com.financefantasy.backend.entity.enums.TransactionType;
import com.financefantasy.backend.exception.ResourceNotFoundException;
import com.financefantasy.backend.repository.TransactionRepository;
import com.financefantasy.backend.repository.UserRepository;
import com.financefantasy.backend.service.impl.TransactionServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransactionServiceImplTest {

    @Mock
    private TransactionRepository transactionRepository;
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private TransactionServiceImpl service;

    private User user;

    @BeforeEach
    void setUp() {
        user = new User(1L, "Viviana", "vivi@mail.com", "hash");
    }

    @Test
    void create_guardaYDevuelveLaTransaccion() {
        var request = new TransactionRequest(
                new BigDecimal("50.00"),
                TransactionType.GASTO,
                Category.MERCADO,
                LocalDate.of(2026, 7, 1),
                "Compras"
        );

        when(userRepository.findByEmail("vivi@mail.com")).thenReturn(Optional.of(user));

        Transaction saved = new Transaction(10L, request.amount(), request.type(),
                request.category(), request.date(), request.description(), user);
        when(transactionRepository.save(any(Transaction.class))).thenReturn(saved);

        //ACT
        TransactionResponse result = service.create("vivi@mail.com", request);

        //ASSERT
        assertThat(result.id()).isEqualTo(10L);
        assertThat(result.amount()).isEqualByComparingTo("50.00");
        assertThat(result.category()).isEqualTo(Category.MERCADO);
        assertThat(result.categoryLabel()).isEqualTo("Mercado");
    }

    @Test
    void getById_lanzaExcepcionSiNoExiste() {
        when(userRepository.findByEmail("vivi@mail.com")).thenReturn(Optional.of(user));

        when(transactionRepository.findByIdAndUserId(99L, 1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getById("vivi@mail.com", 99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Transacción no encontrada");
    }


}