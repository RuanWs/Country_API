package com.api.training.dto;

import java.util.List;

public record CountryResponseDto(
        String name,
        String capital,
        String region,
        Long population,
        Double area,
        Flags flags,
        List<Language> languages,
        List<Currency> currencies
) {
    public record Flags(String png){}
    public record Language (String name){}
    public record Currency(String name){}
}
