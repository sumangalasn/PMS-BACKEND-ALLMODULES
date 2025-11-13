package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.CurrencyRequest;
import com.example.dashboard.admin.dto.response.CurrencyResponse;
import com.example.dashboard.admin.entity.Currency;
import com.example.dashboard.admin.repository.CurrencyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin/currencies")
@RequiredArgsConstructor
public class CurrencyController {

    private final CurrencyService currencyService;
    @PostMapping
    public ResponseEntity<CurrencyResponse> createCurrency(@RequestBody CurrencyRequest request) {
        return ResponseEntity.ok(currencyService.createCurrency(request));
    }
    @PutMapping("/{id}")
    public ResponseEntity<CurrencyResponse> updateCurrency(@PathVariable Long id, @RequestBody CurrencyRequest request) {
        return ResponseEntity.ok(currencyService.updateCurrency(id, request));
    }
    @GetMapping("/{id}")
    public ResponseEntity<CurrencyResponse> getCurrency(@PathVariable Long id) {
        return ResponseEntity.ok(currencyService.getCurrency(id));
    }
    @GetMapping
    public ResponseEntity<List<CurrencyResponse>> getAllCurrencies() {
        return ResponseEntity.ok(currencyService.getAllCurrencies());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCurrency(@PathVariable Long id) {
        currencyService.deleteCurrency(id);
        return ResponseEntity.noContent().build();
    }
    @Service
    @RequiredArgsConstructor
    public static class CurrencyService {

        private final CurrencyRepository currencyRepository;

        public CurrencyResponse createCurrency(CurrencyRequest request) {
            Currency currency = Currency.builder()
                    .name(request.getName())
                    .symbol(request.getSymbol())
                    .currencyCode(request.getCurrencyCode())
                    .build();
            currencyRepository.save(currency);
            return mapToResponse(currency);
        }

        public CurrencyResponse updateCurrency(Long id, CurrencyRequest request) {
            Currency currency = currencyRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Currency not found with id: " + id));

            currency.setName(request.getName());
            currency.setSymbol(request.getSymbol());
            currency.setCurrencyCode(request.getCurrencyCode());

            currencyRepository.save(currency);
            return mapToResponse(currency);
        }

        public CurrencyResponse getCurrency(Long id) {
            Currency currency = currencyRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Currency not found with id: " + id));
            return mapToResponse(currency);
        }

        public List<CurrencyResponse> getAllCurrencies() {
            return currencyRepository.findAll()
                    .stream()
                    .map(this::mapToResponse)
                    .collect(Collectors.toList());
        }

        public void deleteCurrency(Long id) {
            currencyRepository.deleteById(id);
        }

        private CurrencyResponse mapToResponse(Currency currency) {
            return CurrencyResponse.builder()
                    .id(currency.getId())
                    .name(currency.getName())
                    .symbol(currency.getSymbol())
                    .currencyCode(currency.getCurrencyCode())
                    .build();
        }
    }
}
