package com.example.dashboard.admin.dto.response;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FinanceReportResponse {

    private long totalRecords;
    private double totalEarnings;
    private String currency;

    private List<FinanceData> financeDataList;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class FinanceData {
        private String date;
        private Double earnings;
        private String currency;
        private String description;
    }
}
