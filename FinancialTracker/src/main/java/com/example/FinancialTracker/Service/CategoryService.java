package com.example.FinancialTracker.Service;

import com.example.FinancialTracker.model.TransactionCategory;
import com.example.FinancialTracker.repository.TransactionCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final TransactionCategoryRepository repo;

    public CategoryService(TransactionCategoryRepository repo) {
        this.repo = repo;
    }

    // ✅ Save category
    public void save(TransactionCategory category) {
        repo.save(category);
    }

    // ✅ Get all categories
    public List<TransactionCategory> getAll() {
        return repo.findAll();
    }

    // ✅ Get category by ID (required for controller)
    public TransactionCategory getById(Long id) {
        Optional<TransactionCategory> category = repo.findById(id);
        return category.orElse(null);
    }
}