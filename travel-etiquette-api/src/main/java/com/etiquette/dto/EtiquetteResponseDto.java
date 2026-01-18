package com.etiquette.dto;

import com.etiquette.model.EtiquetteTip.Category;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EtiquetteResponseDto {

    private Long id;

    private String countryCode;
    private String countryName;

    private Category category;

    private String title;
    private String description;

    private String doTips;
    private String dontTips;

    private Integer severity;
}
