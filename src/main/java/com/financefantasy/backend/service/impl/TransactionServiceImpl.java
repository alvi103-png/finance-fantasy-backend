package com.financefantasy.backend.service.impl;

import com.financefantasy.backend.dto.request.TransactionRequest;
import com.financefantasy.backend.dto.response.MonthlyResumeResponse;
import com.financefantasy.backend.dto.response.TransactionResponse;
import com.financefantasy.backend.entity.Transaction;
import com.financefantasy.backend.entity.User;
import com.financefantasy.backend.entity.enums.Category;
import com.financefantasy.backend.entity.enums.TransactionType;
import com.financefantasy.backend.exception.ResourceNotFoundException;
import com.financefantasy.backend.mapper.TransactionMapper;
import com.financefantasy.backend.repository.TransactionRepository;
import com.financefantasy.backend.repository.UserRepository;
import com.financefantasy.backend.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public TransactionResponse create(String email, TransactionRequest request) {
        User user = getUser(email);
        Transaction t = TransactionMapper.toEntity(request, user);
        Transaction saved = transactionRepository.save(t);
        return TransactionMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransactionResponse> list(String email, Integer year, Integer month, Category category) {
        User user = getUser(email);
        List<Transaction> txs;

        if (year != null && month != null) {
            LocalDate start = LocalDate.of(year, month, 1);
            LocalDate end = start.withDayOfMonth(start.lengthOfMonth());
            txs = transactionRepository.findByUserIdAndDateBetween(user.getId(), start, end);
        } else {
            txs = transactionRepository.findByUserId(user.getId());
        }

        if (category != null) {
            txs = txs.stream().filter(t -> t.getCategory() == category).toList();
        }

        return txs.stream().map(TransactionMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TransactionResponse getById(String email, Long id) {
        return TransactionMapper.toResponse(findOwned(email, id));
    }

    @Override
    @Transactional
    public TransactionResponse update(String email, Long id, TransactionRequest request) {
        Transaction t = findOwned(email, id);
        TransactionMapper.updateEntity(t, request);
        return TransactionMapper.toResponse(transactionRepository.save(t));
    }

    @Override
    @Transactional
    public void delete(String email, Long id) {
        Transaction t = findOwned(email, id);
        transactionRepository.delete(t);
    }

    @Override
    @Transactional(readOnly = true)
    public MonthlyResumeResponse monthlyResume(String email, int year, int month) {
        User user = getUser(email);
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());
        List<Transaction> txs = transactionRepository.findByUserIdAndDateBetween(user.getId(), start, end);

        BigDecimal totalIngresos = BigDecimal.ZERO;
        BigDecimal totalGastos = BigDecimal.ZERO;
        Map<Category, BigDecimal> gastosPorCategoria = new EnumMap<>(Category.class);

        for (Transaction t : txs) {
            if (t.getType() == TransactionType.INGRESO) {
                totalIngresos = totalIngresos.add(t.getAmount());
            } else {
                totalGastos = totalGastos.add(t.getAmount());
                gastosPorCategoria.merge(t.getCategory(), t.getAmount(), BigDecimal::add);
            }
        }

        BigDecimal balance = totalIngresos.subtract(totalGastos);
        return new MonthlyResumeResponse(totalIngresos, totalGastos, balance, gastosPorCategoria);
    }

    private User getUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
    }

    private Transaction findOwned(String email, Long id) {
        User user = getUser(email);
        return transactionRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Transacción no encontrada"));
    }




}
