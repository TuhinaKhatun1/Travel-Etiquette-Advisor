package com.etiquette.service;

import com.etiquette.dto.EtiquetteResponseDto;
import com.etiquette.model.EtiquetteTip;

public class EtiquetteMapper {

    public static EtiquetteResponseDto toDto(EtiquetteTip tip) {
        return new EtiquetteResponseDto(
        tip.getId(),
        tip.getCountry().getCode(),
        tip.getCountry().getName(),
        tip.getCategory(),
        tip.getTitle(),
        tip.getDescription(),
        tip.getDoTips(),
        tip.getDontTips(),
        tip.getSeverity()
);

    }
}
