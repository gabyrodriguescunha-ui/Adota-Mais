//package com.Grupo1.AdotaMais.controller;
//
//import com.Grupo1.AdotaMais.model.SolicitacaoAdocao;
//import com.Grupo1.AdotaMais.model.SolicitacaoAdocaoRequest;
//import com.Grupo1.AdotaMais.service.SolicitacaoAdocaoService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/solicitacao")
//public class SolicitacaoAdocaoController {
//
//    private SolicitacaoAdocaoService solicitacaoAdocaoService;
//
//    public SolicitacaoAdocaoController(SolicitacaoAdocaoService solicitacaoAdocaoService){
//      this.solicitacaoAdocaoService = solicitacaoAdocaoService;
//    }
//    //creat
//    @PostMapping
//    public SolicitacaoAdocao create(@RequestBody SolicitacaoAdocaoRequest solicitacaoAdocao){
//        return solicitacaoAdocaoService.create(solicitacaoAdocao);
//    }
//    //update
//    @PutMapping
//    public SolicitacaoAdocao update(@PathVariable Long id, @RequestBody SolicitacaoAdocaoRequest solicitacaoAdocao) {
//        return solicitacaoAdocaoService.update(id, solicitacaoAdocao);
//    }
//    //delete
//    @DeleteMapping("/deletar/{id}")
//    public void delete(@PathVariable Long id){
//        solicitacaoAdocaoService.delete(id);
//    }
//    //read all
//    @GetMapping
//    public List<SolicitacaoAdocao> findAll(){
//        return solicitacaoAdocaoService.readAll();
//    }
//    //read by id
//    @GetMapping("/{id}")
//    public SolicitacaoAdocao findyById(@PathVariable Long id){
//        return solicitacaoAdocaoService.readById(id);
//    }
//}

package com.Grupo1.AdotaMais.controller;

import com.Grupo1.AdotaMais.model.SolicitacaoAdocao;
import com.Grupo1.AdotaMais.model.SolicitacaoAdocaoRequest;
import com.Grupo1.AdotaMais.service.SolicitacaoAdocaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/solicitacao")
public class SolicitacaoAdocaoController {

    private final SolicitacaoAdocaoService solicitacaoAdocaoService;

    public SolicitacaoAdocaoController(SolicitacaoAdocaoService solicitacaoAdocaoService) {
        this.solicitacaoAdocaoService = solicitacaoAdocaoService;
    }

    @PostMapping
    public ResponseEntity<SolicitacaoAdocao> create(@RequestBody SolicitacaoAdocaoRequest solicitacaoAdocao) {
        SolicitacaoAdocao salvo = solicitacaoAdocaoService.create(solicitacaoAdocao);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}") // ✅ Adicionado {id} que faltava
    public ResponseEntity<SolicitacaoAdocao> update(
            @PathVariable Long id,
            @RequestBody SolicitacaoAdocaoRequest solicitacaoAdocao) {
        return ResponseEntity.ok(solicitacaoAdocaoService.update(id, solicitacaoAdocao));
    }

    @DeleteMapping("/{id}") // ✅ Removido /deletar
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        solicitacaoAdocaoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<SolicitacaoAdocao> findAll() {
        return solicitacaoAdocaoService.readAll();
    }

    @GetMapping("/{id}") // ✅ Corrigido nome do método
    public SolicitacaoAdocao findById(@PathVariable Long id) {
        return solicitacaoAdocaoService.readById(id);
    }
}
