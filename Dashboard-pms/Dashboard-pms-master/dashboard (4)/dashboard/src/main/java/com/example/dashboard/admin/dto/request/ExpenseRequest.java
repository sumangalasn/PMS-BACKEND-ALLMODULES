package com.example.dashboard.admin.dto.request;

import com.example.dashboard.admin.entity.ExpenseCategory;
import com.example.dashboard.admin.entity.ExpenseStatus;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExpenseRequest {
    private String title;
    private String description;
    private BigDecimal amount;
    private ExpenseCategory category;
    private LocalDate expenseDate;
    private ExpenseStatus status;
    private String paidBy;
    private String paymentMode;
    private String notes;
}
