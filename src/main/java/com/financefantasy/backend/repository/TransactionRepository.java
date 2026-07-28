package com.financefantasy.backend.repository;

import com.financefantasy.backend.entity.Transaction;
import com.financefantasy.backend.entity.enums.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByUserId(Long userId);
    List<Transaction> findByUserIdAndDateBetween(Long userId, LocalDate desde, LocalDate hasta);
    List<Transaction> findByUserIdAndCategory(Long userId, Category category);
    Optional<Transaction> findByIdAndUserId(Long id, Long userId);

    @Modifying
    @Query("delete from Transaction t where t.user.id = :userId")
    void deleteAllByUserId(@Param("userId") Long userId);
}
