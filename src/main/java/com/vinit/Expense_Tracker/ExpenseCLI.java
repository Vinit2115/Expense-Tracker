package com.vinit.Expense_Tracker;

import com.vinit.Expense_Tracker.controller.CategoryController;
import com.vinit.Expense_Tracker.controller.ExpenseController;
import com.vinit.Expense_Tracker.model.Category;
import com.vinit.Expense_Tracker.model.Expense;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

@Component
public class ExpenseCLI implements CommandLineRunner
{
    private final ExpenseController expenseController;
    private final CategoryController categoryController;
    private final ConfigurableApplicationContext context;

    public ExpenseCLI(ExpenseController expenseController, CategoryController categoryController, ConfigurableApplicationContext context)
    {
        this.expenseController = expenseController;
        this.categoryController = categoryController;
        this.context = context;
    }


    private Category selectCategory(Scanner scanner)
    {
        List<Category> categories = categoryController.getAllCategories();

        System.out.println("===== SELECT CATEGORY=====");

        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + " " + categories.get(i).getName());
        }

        System.out.println((categories.size() + 1) + " Create a custom Category?");

        System.out.print("\nEnter your choice: ");

        int choice = scanner.nextInt();

        scanner.nextLine();

        if (choice == categories.size() + 1) {
            System.out.print("Enter new Category name: ");

            String name = scanner.nextLine().trim();

            Category category = new Category();
            category.setName(name);

            try {
                return categoryController.addCategory(category);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                return null;
            }
        }

        if (choice < 1 || choice > categories.size() + 1) {
            System.out.println("Invalid category selection");
            return null;
        }

        return categories.get(choice - 1);

    }

    private void addExpense(Scanner scanner)
    {
        System.out.println("\n===== ADD EXPENSE =====");

        scanner.nextLine();

        System.out.print("Enter expense title: ");
        String title = scanner.nextLine();

        System.out.print("Enter amount: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine());

        Category category = selectCategory(scanner);

        if (category == null) {
            System.out.println("Category creation failed");
            return;
        }

        LocalDate date = LocalDate.now();

        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        Expense expense = new Expense();

        expense.setTitle(title);
        expense.setAmount(amount);
        expense.setCategory(category);
        expense.setDate(date);
        expense.setDescription(description);

        expenseController.addExpense(expense);

        System.out.println("Expense added successfully!");
        System.out.println("-------X---------X-------");
    }

    public void viewAllExpense() {
        System.out.println("\n===== ALL EXPENSES =====");
        List<Expense> expense = expenseController.getAllExpenses();

        if (expense.isEmpty()) {
            System.out.println("No Expense Found!");
            return;
        }

        for (int i = 0; i < expense.size(); i++) {
            Expense expenses = expense.get(i);
            System.out.println("\n" + (i + 1) + "." + expenses.getTitle() +
                    "\n Amount: " + expenses.getAmount() +
                    "\n Category: " + expenses.getCategory().getName() +
                    "\n Date: " + expenses.getDate());
        }

        System.out.println("\n-------X----------X-------");
    }

    public void deleteExpense(Scanner scanner) {
        List<Expense> expense = expenseController.getAllExpenses();

        if (expense.isEmpty()) {
            System.out.println("Nothing to delete");
            return;
        }

        System.out.println("\n===== DELETE EXPENSE =====");

        for (int i = 0; i < expense.size(); i++) {
            Expense expenses = expense.get(i);

            System.out.println((i + 1) + " " +
                    expenses.getTitle() + " " +
                    expenses.getAmount());
        }
        System.out.println("Select the Expense to delete: ");

        int choice = scanner.nextInt();

        if (choice < 1 || choice > expense.size()) {
            System.out.println("Invalid choice!");
            return;
        }
        Expense selectedExpense = expense.get(choice - 1);

        System.out.println("Are you sure you want to delete this Expense " + selectedExpense.getTitle() + "Y/N");

        String confirmation = scanner.next();

        if (confirmation.equalsIgnoreCase("Y")) {
            expenseController.deleteExpense(selectedExpense.getId());
            System.out.println("Expense deleted successfully!");
        } else {
            System.out.println("Deletion cancelled");
        }

    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    addExpense(scanner);
                    break;

                case 2:
                    viewAllExpense();
                    break;

                case 3:
                    deleteExpense(scanner);
                    break;

                case 4:
                    System.out.println("Exiting...");
                    int exitCode= SpringApplication.exit(context);
                    System.exit(exitCode);
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}


