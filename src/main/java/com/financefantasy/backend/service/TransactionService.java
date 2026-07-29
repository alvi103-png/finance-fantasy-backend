package com.financefantasy.backend.service;

import com.financefantasy.backend.dto.request.TransactionRequest;
import com.financefantasy.backend.dto.response.MonthlyResumeResponse;
import com.financefantasy.backend.dto.response.TransactionResponse;
import com.financefantasy.backend.entity.enums.Category;
import com.financefantasy.backend.dto.response.MonthlyHistoryResponse;

import java.util.List;

public interface TransactionService {

    TransactionResponse create(String email, TransactionRequest request);

    List<TransactionResponse> list(String email, Integer year, Integer month, Category category);

    TransactionResponse getById(String email, Long id);

    TransactionResponse update(String email, Long id,  TransactionRequest request);

    void delete(String email, Long id);

    MonthlyResumeResponse monthlyResume(String email, int year, int month);

    List<MonthlyHistoryResponse> history(String email, int months);
}
