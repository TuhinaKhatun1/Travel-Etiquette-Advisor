package com.etiquette.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CountryResponseDto {

    private String code;
    private String name;
    private String capital;
    private String language;
    private String currency;
    private String continent;
    private String description;
}
