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
public class IncomeController {

    private final FinanceService financeService;
    private final UserService userService;
    private final CategoryRepository categoryRepository;

    @Autowired
    public IncomeController(FinanceService financeService, UserService userService,
                             CategoryRepository categoryRepository) {
        this.financeService = financeService;
        this.userService = userService;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/addIncome")
    public String showForm(Model model) {
        model.addAttribute("categories", categoryRepository.findByType(Category.Type.INCOME));
        return "add-income"; // templates/add-income.html
    }

    @PostMapping("/addIncome")
    public String addIncome(@AuthenticationPrincipal UserDetails principal,
                             @RequestParam BigDecimal amount,
                             @RequestParam String description,
                             @RequestParam LocalDate date,
                             @RequestParam Long categoryId) {
        User user = userService.findByUsername(principal.getUsername());
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid category"));

        financeService.addIncome(user, category, amount, description, date);

        return "redirect:/dashboard";
    }
}
