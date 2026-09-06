package com.financemanager.controller;

import com.financemanager.entity.Category;
import com.financemanager.entity.User;
import com.financemanager.repository.CategoryRepository;
import com.financemanager.service.FinanceService;
import com.financemanager.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDate;

@Controller
public class ExpenseController {

    private final FinanceService financeService;
    private final UserService userService;
    private final CategoryRepository categoryRepository;

    @Autowired
    public ExpenseController(FinanceService financeService, UserService userService,
                              CategoryRepository categoryRepository) {
        this.financeService = financeService;
        this.userService = userService;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/addExpense")
    public String showForm(Model model) {
        model.addAttribute("categories", categoryRepository.findByType(Category.Type.EXPENSE));
        return "add-expense"; // templates/add-expense.html
    }

    @PostMapping("/addExpense")
    public String addExpense(@AuthenticationPrincipal UserDetails principal,
                              @RequestParam BigDecimal amount,
                              @RequestParam String description,
                              @RequestParam LocalDate date,
                              @RequestParam Long categoryId,
                              Model model) {
        User user = userService.findByUsername(principal.getUsername());
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid category"));

        financeService.addExpense(user, category, amount, description, date);

        String budgetWarning = financeService.checkBudgetStatus(user.getId(), categoryId, date);
        model.addAttribute("budgetWarning", budgetWarning);

        return "redirect:/dashboard";
    }
}
