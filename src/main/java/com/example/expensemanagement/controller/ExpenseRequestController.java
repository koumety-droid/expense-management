package com.example.expensemanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.expensemanagement.model.ExpenseRequest;

import jakarta.validation.Valid;

@Controller
public class ExpenseRequestController {
    @GetMapping("/expense-requests/new")
    public String showForm(Model model) {
        ExpenseRequest expenseRequest = new ExpenseRequest();
        model.addAttribute("expenseRequest", expenseRequest);
        return "expense-request-form";
    }

    @PostMapping("/expense-requests")
public String submit(
        @Valid
        @ModelAttribute("expenseRequest") ExpenseRequest expenseRequest,
        BindingResult bindingResult) {

    if (bindingResult.hasErrors()) {
        return "expense-request-form";
    }

    return "redirect:/expense-requests/new";
}

}
