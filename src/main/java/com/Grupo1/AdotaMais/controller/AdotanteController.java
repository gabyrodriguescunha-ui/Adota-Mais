package com.Grupo1.AdotaMais.controller;

import com.Grupo1.AdotaMais.model.Adotante;
import com.Grupo1.AdotaMais.model.AdotanteRequest;
import com.Grupo1.AdotaMais.service.AdotanteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/adotante")
public class AdotanteController {

    private final AdotanteService adotanteService;

    public AdotanteController(AdotanteService adotanteService) {
        this.adotanteService = adotanteService;
    }

    @PostMapping
    public ResponseEntity<Adotante> create(@RequestBody AdotanteRequest adotanteRequest) {
        Adotante salvo = adotanteService.create(adotanteRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Adotante> update(@PathVariable Long id, @RequestBody AdotanteRequest adotanteRequest) {
        return ResponseEntity.ok(adotanteService.update(id, adotanteRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        adotanteService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<Adotante> findAll() {
        return adotanteService.readAll();
    }

    @GetMapping("/{id}")
    public Adotante findById(@PathVariable Long id) {
        return adotanteService.readById(id);
    }
}