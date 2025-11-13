package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.ExpenseRequest;
import com.example.dashboard.admin.dto.response.ExpenseResponse;
import com.example.dashboard.admin.entity.*;
import com.example.dashboard.admin.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseResponse addExpense(ExpenseRequest request) {
        Expense expense = Expense.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .amount(request.getAmount())
                .category(request.getCategory())
                .expenseDate(request.getExpenseDate())
                .status(request.getStatus() != null ? request.getStatus() : ExpenseStatus.PENDING)
                .paidBy(request.getPaidBy())
                .paymentMode(request.getPaymentMode())
                .notes(request.getNotes())
                .build();

        expenseRepository.save(expense);
        return mapToResponse(expense);
    }

    public List<ExpenseResponse> getAllExpenses() {
        return expenseRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ExpenseResponse getExpenseById(Long id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found with ID: " + id));
        return mapToResponse(expense);
    }

    public List<ExpenseResponse> getExpensesByStatus(String status) {
        ExpenseStatus expenseStatus = ExpenseStatus.valueOf(status.toUpperCase());
        return expenseRepository.findByStatus(expenseStatus)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ExpenseResponse updateExpense(Long id, ExpenseRequest request) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found with ID: " + id));

        expense.setTitle(request.getTitle());
        expense.setDescription(request.getDescription());
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setStatus(request.getStatus());
        expense.setPaidBy(request.getPaidBy());
        expense.setPaymentMode(request.getPaymentMode());
        expense.setNotes(request.getNotes());

        expenseRepository.save(expense);
        return mapToResponse(expense);
    }

    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }

    private ExpenseResponse mapToResponse(Expense expense) {
        return ExpenseResponse.builder()
                .id(expense.getId())
                .title(expense.getTitle())
                .description(expense.getDescription())
                .amount(expense.getAmount())
                .category(expense.getCategory())
                .expenseDate(expense.getExpenseDate())
                .status(expense.getStatus())
                .paidBy(expense.getPaidBy())
                .paymentMode(expense.getPaymentMode())
                .notes(expense.getNotes())
                .createdAt(expense.getCreatedAt())
                .updatedAt(expense.getUpdatedAt())
                .build();
    }
}
