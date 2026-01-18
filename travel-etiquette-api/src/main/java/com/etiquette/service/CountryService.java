package com.etiquette.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.etiquette.dto.CountryResponseDto;
import com.etiquette.model.Country;
import com.etiquette.repository.CountryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CountryService {
    

    private final CountryRepository countryRepository;

    // GET all countries
    public List<CountryResponseDto> getAllCountries() {
        return countryRepository.findAll()
                .stream()
                .map(CountryMapper::toDto)
                .toList();
    }
    

    // GET country by CODE (FINAL, SAFE VERSION)
    public CountryResponseDto getCountryByCode(String code) {

        if (code == null || code.isBlank()) {
            throw new RuntimeException("Country code cannot be empty");
        }

        String normalizedCode = code.trim().toUpperCase();

        Country country = countryRepository.findByCode(normalizedCode)
                .orElseThrow(() ->
                        new RuntimeException("Country not found for code: " + normalizedCode)
                );

        return CountryMapper.toDto(country);
    }
}
