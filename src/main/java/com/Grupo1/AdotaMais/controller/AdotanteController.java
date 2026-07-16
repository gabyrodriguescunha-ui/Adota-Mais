package com.Grupo1.AdotaMais.controller;

import com.Grupo1.AdotaMais.model.Adotante;
import com.Grupo1.AdotaMais.model.AdotanteRequest;
import com.Grupo1.AdotaMais.service.AdotanteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/adotante")
public class AdotanteController {

    private AdotanteService adotanteService;

    public AdotanteController(AdotanteService adotanteService) {
        this.adotanteService = adotanteService;
    }

    //create
    @PostMapping
    public Adotante creat(@RequestBody AdotanteRequest adotante) {
        return adotanteService.create(adotante);
    }

    //update
    public Adotante update(@RequestBody AdotanteRequest adotante) {
        return adotanteService.create(adotante);
    }

    //delete
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        adotanteService.delete(id);
    }

    // read all

    @GetMapping
    public List<Adotante> findAll() {
        return adotanteService.readAll();
    }
    //read by id
    @GetMapping("/{id}")
    public Adotante findById(@PathVariable Long id) {
        return adotanteService.readById(id);
    }

    }


