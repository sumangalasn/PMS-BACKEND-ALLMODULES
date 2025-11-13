package com.example.dashboard.admin.dto.response;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IncomeExpenseReportResponse {

    private double totalIncome;
    private double totalExpense;
    private String currency;
    private List<IncomeExpenseData> chartData;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class IncomeExpenseData {
        private String date;
        private double income;
        private double expense;
    }
}
