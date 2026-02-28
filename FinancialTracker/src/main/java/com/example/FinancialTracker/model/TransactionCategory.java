package com.example.FinancialTracker.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class TransactionCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
}
