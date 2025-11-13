package com.example.dashboard.admin.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CurrencyResponse {
    private Long id;
    private String name;
    private String symbol;
    private String currencyCode;
}
