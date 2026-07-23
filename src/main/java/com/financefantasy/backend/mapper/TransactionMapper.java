package com.financefantasy.backend.mapper;

import com.financefantasy.backend.dto.request.TransactionRequest;
import com.financefantasy.backend.dto.response.TransactionResponse;
import com.financefantasy.backend.entity.Transaction;
import com.financefantasy.backend.entity.User;

public class TransactionMapper {

    private TransactionMapper () {
    }
    public static Transaction toEntity(TransactionRequest request, User user) {
        Transaction t =  new Transaction();
        t.setAmount(request.amount());
        t.setType(request.type());
        t.setCategory(request.category());
        t.setDate(request.date());
        t.setDescription(request.description());
        t.setUser(user);
        return t;
    }

    public static void updateEntity(Transaction t, TransactionRequest request) {
        t.setAmount(request.amount());
        t.setType(request.type());
        t.setCategory(request.category());
        t.setDate(request.date());
        t.setDescription(request.description());
    }

    public static TransactionResponse toResponse(Transaction t) {
        return new TransactionResponse(
                t.getId(),
                t.getAmount(),
                t.getType(),
                t.getCategory(),
                t.getCategory().getDisplayName(),
                t.getDate(),
                t.getDescription()
        );
    }
}
