package com.etiquette.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.etiquette.model.Country;

@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {

    Optional<Country> findByName(String name);

    Optional<Country> findByCode(String code);

    List<Country> findByContinent(String continent);

    List<Country> findByNameContainingIgnoreCase(String name);
}
