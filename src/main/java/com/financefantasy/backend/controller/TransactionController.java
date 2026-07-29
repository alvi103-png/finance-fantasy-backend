package com.financefantasy.backend.controller;

import com.financefantasy.backend.dto.request.TransactionRequest;
import com.financefantasy.backend.dto.response.MonthlyResumeResponse;
import com.financefantasy.backend.dto.response.TransactionResponse;
import com.financefantasy.backend.entity.enums.Category;
import com.financefantasy.backend.service.TransactionService;
import com.financefantasy.backend.dto.response.MonthlyHistoryResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionResponse> create(
            Authentication auth,
            @Valid @RequestBody TransactionRequest request
    ) {
        TransactionResponse response = transactionService.create(auth.getName(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TransactionResponse>> list(
            Authentication auth,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) Category category
    ) {
        return ResponseEntity.ok(transactionService.list(auth.getName(), year, month, category));
    }


    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponse> getById(
            Authentication auth,
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(transactionService.getById(auth.getName(), id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransactionResponse> update(
            Authentication auth,
            @PathVariable Long id,
            @Valid @RequestBody TransactionRequest request
    ) {
        return ResponseEntity.ok(transactionService.update(auth.getName(), id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete (
            Authentication auth,
            @PathVariable Long id
    ) {
       transactionService.delete(auth.getName(), id);
       return ResponseEntity.noContent().build();
    }

    @GetMapping("/summary")
    public ResponseEntity<MonthlyResumeResponse> summary(
            Authentication auth,
            @RequestParam int year,
            @RequestParam int month
    ) {
        return ResponseEntity.ok(transactionService.monthlyResume(auth.getName(), year, month));
    }

    @GetMapping("/summary/history")
    public ResponseEntity<List<MonthlyHistoryResponse>> history(
            Authentication auth,
            @RequestParam(defaultValue = "12") int months
    )  {
        return ResponseEntity.ok(transactionService.history(auth.getName(), months));
    }
}
