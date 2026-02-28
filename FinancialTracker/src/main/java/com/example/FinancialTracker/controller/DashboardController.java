package com.example.FinancialTracker.controller;


import com.example.FinancialTracker.Service.CategoryService;
import com.example.FinancialTracker.Service.TransactionService;
import com.example.FinancialTracker.model.Transaction;
import com.example.FinancialTracker.model.TransactionCategory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

import java.beans.PropertyEditorSupport;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class DashboardController {

    private final TransactionService transactionService;
    private final CategoryService categoryService;

    public DashboardController(TransactionService transactionService, CategoryService categoryService) {
        this.transactionService = transactionService;
        this.categoryService = categoryService;
    }

    // ✅ Custom Binder to convert String -> TransactionCategory
    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(TransactionCategory.class, new PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                if (text == null || text.isBlank()) {
                    setValue(null);
                } else {
                    try {
                        Long id = Long.parseLong(text);
                        setValue(categoryService.getById(id));
                    } catch (NumberFormatException e) {
                        setValue(null);
                    }
                }
            }
        });
    }

    // ✅ Dashboard (list + add forms)
    @GetMapping("/")
    public String dashboard(Model model) {
        List<Transaction> transactions = transactionService.getAll();
        List<TransactionCategory> categories = categoryService.getAll();

        // compute totals by category
        Map<String, Double> totals = new LinkedHashMap<>();
        for (TransactionCategory cat : categories) {
            double total = transactions.stream()
                    .filter(t -> t.getCategory() != null && t.getCategory().getId().equals(cat.getId()))
                    .mapToDouble(Transaction::getAmount)
                    .sum();
            totals.put(cat.getName(), total);
        }

        model.addAttribute("transactions", transactions);
        model.addAttribute("categories", categories);
        model.addAttribute("transaction", new Transaction());
        model.addAttribute("category", new TransactionCategory());
        model.addAttribute("categoryTotals", totals);

        return "dashboard";
    }

    // ✅ Add new Category
    @PostMapping("/addCategory")
    public String addCategory(@ModelAttribute TransactionCategory category) {
        categoryService.save(category);
        return "redirect:/";
    }

    // ✅ Add new Transaction
    @PostMapping("/addTransaction")
    public String addTransaction(@ModelAttribute Transaction transaction) {
        transactionService.save(transaction);
        return "redirect:/";
    }
}