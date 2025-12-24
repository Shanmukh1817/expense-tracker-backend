 package com.expensetracker.controller;

import com.expensetracker.entity.Expense;
import com.expensetracker.entity.User;
import com.expensetracker.repository.ExpenseRepository;
import com.expensetracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private UserRepository userRepository;

    // 🔹 TEMP: using email directly (JWT will replace this)
    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // ✅ ADD EXPENSE
    @PostMapping
    public Expense addExpense(
            @RequestParam String email,
            @RequestBody Expense expense) {

        User user = getUserByEmail(email);
        expense.setUser(user);
        expense.setDate(LocalDate.now());

        return expenseRepository.save(expense);
    }

    // ✅ GET ALL EXPENSES (USER)
    @GetMapping
    public List<Expense> getExpenses(@RequestParam String email) {
        User user = getUserByEmail(email);
        return expenseRepository.findByUser(user);
    }

    // ✅ DELETE EXPENSE
    @DeleteMapping("/{id}")
    public String deleteExpense(@PathVariable Long id) {
        expenseRepository.deleteById(id);
        return "Expense deleted";
    }
}
