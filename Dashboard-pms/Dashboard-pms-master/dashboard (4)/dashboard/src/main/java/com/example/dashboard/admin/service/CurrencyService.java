package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.CurrencyRequest;
import com.example.dashboard.admin.dto.response.CurrencyResponse;
import com.example.dashboard.admin.entity.Currency;
import com.example.dashboard.admin.repository.CurrencyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CurrencyService {

    private final CurrencyRepository currencyRepository;

    // ✅ CREATE
    public CurrencyResponse createCurrency(CurrencyRequest request) {
        Currency currency = Currency.builder()
                .name(request.getName())
                .symbol(request.getSymbol())
                .currencyCode(request.getCurrencyCode())
                .build();
        currencyRepository.save(currency);
        return mapToResponse(currency);
    }

    // ✅ UPDATE
    public CurrencyResponse updateCurrency(Long id, CurrencyRequest request) {
        Currency currency = currencyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Currency not found with id: " + id));

        currency.setName(request.getName());
        currency.setSymbol(request.getSymbol());
        currency.setCurrencyCode(request.getCurrencyCode());

        currencyRepository.save(currency);
        return mapToResponse(currency);
    }

    // ✅ GET BY ID
    public CurrencyResponse getCurrency(Long id) {
        Currency currency = currencyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Currency not found with id: " + id));
        return mapToResponse(currency);
    }

    // ✅ GET ALL
    public List<CurrencyResponse> getAllCurrencies() {
        return currencyRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ DELETE
    public void deleteCurrency(Long id) {
        currencyRepository.deleteById(id);
    }

    // ✅ Mapper (Entity → DTO)
    private CurrencyResponse mapToResponse(Currency currency) {
        return CurrencyResponse.builder()
                .id(currency.getId())
                .name(currency.getName())
                .symbol(currency.getSymbol())
                .currencyCode(currency.getCurrencyCode())
                .build();
    }
}
