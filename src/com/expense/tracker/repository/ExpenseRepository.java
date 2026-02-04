package com.expense.tracker.repository;

import com.expense.tracker.model.Expense;
import com.expense.tracker.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExpenseRepository {

    public void addExpense(Expense expense) {

        String sql =
            "INSERT INTO expenses " +
            "(expense_id, category, amount, description, expense_date) " +
            "VALUES (expense_seq.NEXTVAL, ?, ?, ?, SYSDATE)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, expense.getCategory());
            ps.setDouble(2, expense.getAmount());
            ps.setString(3, expense.getDescription());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Expense> getAllExpenses() {

        List<Expense> list = new ArrayList<>();
        String sql = "SELECT * FROM expenses ORDER BY expense_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Expense exp = new Expense();
                exp.setExpenseId(rs.getInt("expense_id"));
                exp.setCategory(rs.getString("category"));
                exp.setAmount(rs.getDouble("amount"));
                exp.setDescription(rs.getString("description"));
                exp.setExpenseDate(rs.getDate("expense_date"));

                list.add(exp);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void deleteExpense(int expenseId) {

        String sql = "DELETE FROM expenses WHERE expense_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, expenseId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

	public void addExpense(String category, double amount, String description) {
		// TODO Auto-generated method stub
		
	}
}
