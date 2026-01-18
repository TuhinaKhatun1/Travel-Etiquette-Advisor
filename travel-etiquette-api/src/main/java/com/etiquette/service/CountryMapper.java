package com.etiquette.service;

import com.etiquette.dto.CountryResponseDto;
import com.etiquette.model.Country;

public class CountryMapper {

    public static CountryResponseDto toDto(Country country) {
        return new CountryResponseDto(
                country.getCode(),
                country.getName(),
                country.getCapital(),
                country.getLanguage(),
                country.getCurrency(),
                country.getContinent(),
                country.getDescription()
        );
    }
}
