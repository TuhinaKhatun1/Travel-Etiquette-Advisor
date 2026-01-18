package com.etiquette.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.etiquette.dto.EtiquetteResponseDto;
import com.etiquette.model.EtiquetteTip;
import com.etiquette.service.EtiquetteService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/etiquette")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class EtiquetteController {

    private final EtiquetteService etiquetteService;

    // ✅ SINGLE, CLEAN GET ENDPOINT WITH QUERY PARAMS
    // /api/etiquette
    // /api/etiquette?countryCode=IN
    // /api/etiquette?category=GREETING
    // /api/etiquette?countryCode=IN&category=GREETING
    @GetMapping
public ResponseEntity<List<EtiquetteResponseDto>> getEtiquette(
        @RequestParam Optional<String> countryCode,
        @RequestParam Optional<EtiquetteTip.Category> category,
        @RequestParam Optional<String> sort) {

    return ResponseEntity.ok(
            etiquetteService.filterEtiquette(countryCode, category, sort)
    );
}


    // POST - Create etiquette tip
    @PostMapping
    public ResponseEntity<EtiquetteTip> createEtiquetteTip(
            @RequestBody EtiquetteTip tip) {

        return ResponseEntity.ok(etiquetteService.createEtiquetteTip(tip));
    }

    // PUT - Update etiquette tip
    @PutMapping("/{id}")
    public ResponseEntity<EtiquetteTip> updateEtiquetteTip(
            @PathVariable Long id,
            @RequestBody EtiquetteTip tip) {

        return ResponseEntity.ok(
                etiquetteService.updateEtiquetteTip(id, tip)
        );
    }

    // DELETE etiquette tip
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEtiquetteTip(@PathVariable Long id) {
        etiquetteService.deleteEtiquetteTip(id);
        return ResponseEntity.ok("Etiquette tip deleted successfully");
    }
}
