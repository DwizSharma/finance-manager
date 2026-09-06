package com.financemanager.service;

import com.financemanager.entity.*;
import com.financemanager.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
public class FinanceService {

    private final IncomeRepository incomeRepository;
    private final ExpenseRepository expenseRepository;
    private final BudgetRepository budgetRepository;

    @Autowired
    public FinanceService(IncomeRepository incomeRepository,
                           ExpenseRepository expenseRepository,
                           BudgetRepository budgetRepository) {
        this.incomeRepository = incomeRepository;
        this.expenseRepository = expenseRepository;
        this.budgetRepository = budgetRepository;
    }

    public Income addIncome(User user, Category category, BigDecimal amount, String description, LocalDate date) {
        Income income = new Income(amount, description, date, user, category);
        return incomeRepository.save(income);
    }

    /**
     * Adds an expense and returns a warning message if it pushes the user
     * over their monthly budget cap for that category (Slide 9: real-time budget alerts).
     */
    public Expense addExpense(User user, Category category, BigDecimal amount, String description, LocalDate date) {
        Expense expense = new Expense(amount, description, date, user, category);
        return expenseRepository.save(expense);
    }

    public String checkBudgetStatus(Long userId, Long categoryId, LocalDate date) {
        YearMonth month = YearMonth.from(date);
        LocalDate start = month.atDay(1);
        LocalDate end = month.atEndOfMonth();

        BigDecimal spent = expenseRepository.sumByUserAndCategoryAndDateRange(userId, categoryId, start, end);

        return budgetRepository.findByUserIdAndCategoryId(userId, categoryId)
                .map(budget -> {
                    if (spent.compareTo(budget.getMonthlyLimit()) > 0) {
                        return String.format("Budget exceeded! Spent %.2f of %.2f limit.",
                                spent, budget.getMonthlyLimit());
                    }
                    return String.format("Within budget: %.2f of %.2f used.",
                            spent, budget.getMonthlyLimit());
                })
                .orElse("No budget set for this category.");
    }

    /** Real-time net balance = total income - total expenses (all-time). */
    public BigDecimal getNetBalance(Long userId) {
        LocalDate start = LocalDate.of(1970, 1, 1);
        LocalDate end = LocalDate.now();
        BigDecimal totalIncome = incomeRepository.sumByUserAndDateRange(userId, start, end);
        BigDecimal totalExpense = expenseRepository.sumByUserAndDateRange(userId, start, end);
        return totalIncome.subtract(totalExpense);
    }

    /** Monthly aggregate summary for the dashboard. */
    public BigDecimal getMonthlyIncome(Long userId, YearMonth month) {
        return incomeRepository.sumByUserAndDateRange(userId, month.atDay(1), month.atEndOfMonth());
    }

    public BigDecimal getMonthlyExpense(Long userId, YearMonth month) {
        return expenseRepository.sumByUserAndDateRange(userId, month.atDay(1), month.atEndOfMonth());
    }

    public List<Income> getIncomeHistory(Long userId) {
        return incomeRepository.findByUserIdOrderByDateDesc(userId);
    }

    public List<Expense> getExpenseHistory(Long userId) {
        return expenseRepository.findByUserIdOrderByDateDesc(userId);
    }

    public List<Budget> getBudgets(Long userId) {
        return budgetRepository.findByUserId(userId);
    }
}
