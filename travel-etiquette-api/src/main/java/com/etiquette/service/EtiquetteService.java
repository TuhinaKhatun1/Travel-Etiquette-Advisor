package com.etiquette.service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.etiquette.dto.EtiquetteResponseDto;
import com.etiquette.model.Country;
import com.etiquette.model.EtiquetteTip;
import com.etiquette.repository.CountryRepository;
import com.etiquette.repository.EtiquetteTipRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EtiquetteService {

    private final EtiquetteTipRepository tipRepository;
    private final CountryRepository countryRepository;

    /**
     * 🔥 SINGLE SOURCE OF TRUTH
     * Handles:
     * - country filtering
     * - category filtering
     * - severity sorting
     */
    public List<EtiquetteResponseDto> filterEtiquette(
            Optional<String> countryCode,
            Optional<EtiquetteTip.Category> category,
            Optional<String> sort) {

        List<EtiquetteTip> tips;

        if (countryCode.isPresent() && category.isPresent()) {
            Country country = countryRepository.findByCode(countryCode.get())
                    .orElseThrow(() -> new RuntimeException("Country not found"));
            tips = tipRepository.findByCountryAndCategory(country, category.get());

        } else if (countryCode.isPresent()) {
            Country country = countryRepository.findByCode(countryCode.get())
                    .orElseThrow(() -> new RuntimeException("Country not found"));
            tips = tipRepository.findByCountry(country);

        } else if (category.isPresent()) {
            tips = tipRepository.findByCategory(category.get());

        } else {
            tips = tipRepository.findAll();
        }

        // 🔥 Severity sorting (HIGH → LOW)
        if (sort.isPresent() && sort.get().equalsIgnoreCase("severity")) {
            tips.sort(
                Comparator.comparing(EtiquetteTip::getSeverity).reversed()
            );
        }

        return tips.stream()
                .map(EtiquetteMapper::toDto)
                .toList();
    }

    // CREATE etiquette tip
    public EtiquetteTip createEtiquetteTip(EtiquetteTip tip) {
        return tipRepository.save(tip);
    }

    // UPDATE etiquette tip
    public EtiquetteTip updateEtiquetteTip(Long id, EtiquetteTip tipDetails) {
        return tipRepository.findById(id)
                .map(tip -> {
                    tip.setTitle(tipDetails.getTitle());
                    tip.setDescription(tipDetails.getDescription());
                    tip.setCategory(tipDetails.getCategory());
                    tip.setDoTips(tipDetails.getDoTips());
                    tip.setDontTips(tipDetails.getDontTips());
                    tip.setSeverity(tipDetails.getSeverity());
                    return tipRepository.save(tip);
                })
                .orElseThrow(() -> new RuntimeException("EtiquetteTip not found"));
    }

    // DELETE etiquette tip
    public void deleteEtiquetteTip(Long id) {
        tipRepository.deleteById(id);
    }
}
