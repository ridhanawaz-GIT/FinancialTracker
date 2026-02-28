package com.example.FinancialTracker.repository;


import com.example.FinancialTracker.model.TransactionCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionCategoryRepository extends JpaRepository<TransactionCategory, Long> {
    }
