package com.etiquette.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.etiquette.model.Country;
import com.etiquette.model.EtiquetteTip;

public interface EtiquetteTipRepository extends JpaRepository<EtiquetteTip, Long> {

    List<EtiquetteTip> findByCountry(Country country);

    List<EtiquetteTip> findByCategory(EtiquetteTip.Category category);

    List<EtiquetteTip> findByCountryAndCategory(
            Country country,
            EtiquetteTip.Category category
    );
}
