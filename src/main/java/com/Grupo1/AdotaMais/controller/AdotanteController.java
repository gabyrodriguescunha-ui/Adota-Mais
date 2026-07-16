//package com.Grupo1.AdotaMais.controller;
//
//import com.Grupo1.AdotaMais.model.Adotante;
//import com.Grupo1.AdotaMais.model.AdotanteRequest;
//import com.Grupo1.AdotaMais.service.AdotanteService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/adotante")
//public class AdotanteController {
//
//    private AdotanteService adotanteService;
//
//    public AdotanteController(AdotanteService adotanteService) {
//        this.adotanteService = adotanteService;
//    }
//
//    //create
//    @PostMapping
//    public Adotante creat(@RequestBody AdotanteRequest adotante) {
//        return adotanteService.create(adotante);
//    }
//
//    //update
//    public Adotante update(@RequestBody AdotanteRequest adotante) {
//        return adotanteService.create(adotante);
//    }
//
//    //delete
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Long id){
//        adotanteService.delete(id);
//    }
//
//    // read all
//
//    @GetMapping
//    public List<Adotante> findAll() {
//        return adotanteService.readAll();
//    }
//    //read by id
//    @GetMapping("/{id}")
//    public Adotante findById(@PathVariable Long id) {
//        return adotanteService.readById(id);
//    }
//}
package com.Grupo1.AdotaMais.controller;

import com.Grupo1.AdotaMais.model.Adotante;
import com.Grupo1.AdotaMais.model.AdotanteRequest;
import com.Grupo1.AdotaMais.service.AdotanteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
@RequestMapping("/adotante")
public class AdotanteController {

    // ✅ Atributo final (boa prática para injeção via construtor)
    private final AdotanteService adotanteService;

    // ✅ Injeção via construtor (recomendado pelo Spring)
    public AdotanteController(AdotanteService adotanteService) {
        this.adotanteService = adotanteService;
    }

    // ✅ Corrigido nome do método + retorna 201 CREATED
    @PostMapping
    public ResponseEntity<Adotante> create(@RequestBody AdotanteRequest adotante) {
        Adotante salvo = adotanteService.create(adotante);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    // ✅ Adicionado @PutMapping + id na rota + chama método correto do service
    @PutMapping("/{id}")
    public ResponseEntity<Adotante> update(
            @PathVariable Long id,
            @RequestBody AdotanteRequest adotante) {
        return ResponseEntity.ok(adotanteService.update(id, adotante));
    }

    // ✅ Retorna 204 NO CONTENT após exclusão
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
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