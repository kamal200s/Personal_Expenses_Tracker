package com.expense.tracker.main;

import com.expense.tracker.model.Expense;
import com.expense.tracker.service.ExpenseService;

import java.util.List;
import java.util.Scanner;

public class ExpenseTrackerApp {

    public static void main(String[] args) {

        ExpenseService service = new ExpenseService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1 Add Expense");
            System.out.println("2 View Expenses");
            System.out.println("3 Delete Expense");
            System.out.println("0 Exit");

            System.out.print("Choose: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Category: ");
                    String cat = sc.nextLine();

                    System.out.print("Amount: ");
                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid amount");
                        sc.nextLine();
                        break;
                    }
                    double amt = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Description: ");
                    String desc = sc.nextLine();

                    service.addExpense(cat, amt, desc);
                    break;

                case 2:
                    List<Expense> list =
                            service.viewAllExpenses();
                    list.forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter Expense ID: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid ID");
                        sc.nextLine();
                        break;
                    }
                    int id = sc.nextInt();
                    sc.nextLine();

                    service.deleteExpense(id);
                    break;

                case 0:
                    System.out.println("Goodbye");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
