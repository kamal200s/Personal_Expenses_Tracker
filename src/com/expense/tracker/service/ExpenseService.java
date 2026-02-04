package com.expense.tracker.service;

import com.expense.tracker.model.Expense;
import com.expense.tracker.repository.ExpenseRepository;

import java.util.List;

public class ExpenseService {

    private ExpenseRepository repo = new ExpenseRepository();

    public void addExpense(String category,
                           double amount,
                           String description) {

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        Expense expense = new Expense();
        expense.setCategory(category);
        expense.setAmount(amount);
        expense.setDescription(description);

        repo.addExpense(expense);
        System.out.println("Expense saved in database");
    }

    public List<Expense> viewAllExpenses() {
        return repo.getAllExpenses();
    }

    public void deleteExpense(int expenseId) {
        repo.deleteExpense(expenseId);
        System.out.println("Expense deleted");
    }
}
