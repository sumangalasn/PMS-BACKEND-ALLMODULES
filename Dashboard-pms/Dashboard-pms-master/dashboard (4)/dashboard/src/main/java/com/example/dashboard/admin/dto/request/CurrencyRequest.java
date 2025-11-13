package com.example.dashboard.admin.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CurrencyRequest {
    private String name;
    private String symbol;
    private String currencyCode;
}
