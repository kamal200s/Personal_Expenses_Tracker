package com.expense.tracker.model;

import java.sql.Date;

public class Expense {

    private int expenseId;
    private String category;
    private double amount;
    private String description;
    private Date expenseDate;

    // REQUIRED by repository & JDBC
    public Expense() {
    }

    public int getExpenseId() {
        return expenseId;
    }

    public void setExpenseId(int expenseId) {
        this.expenseId = expenseId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getExpenseDate() {
        return expenseDate;
    }

    public void setExpenseDate(Date expenseDate) {
        this.expenseDate = expenseDate;
    }

    @Override
    public String toString() {
        return expenseId + " | " +
               expenseDate + " | " +
               category + " | " +
               amount + " | " +
               description;
    }
}
