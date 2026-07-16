package com.Grupo1.AdotaMais.controller;

import com.Grupo1.AdotaMais.model.SolicitacaoAdocao;
import com.Grupo1.AdotaMais.model.SolicitacaoAdocaoRequest;
import com.Grupo1.AdotaMais.service.SolicitacaoAdocaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/solicitacao")
public class SolicitacaoAdocaoController {

    private SolicitacaoAdocaoService solicitacaoAdocaoService;

    public SolicitacaoAdocaoController(SolicitacaoAdocaoService solicitacaoAdocaoService){
      this.solicitacaoAdocaoService = solicitacaoAdocaoService;
    }
    //creat
    @PostMapping
    public SolicitacaoAdocao create(@RequestBody SolicitacaoAdocaoRequest solicitacaoAdocao){
        return solicitacaoAdocaoService.create(solicitacaoAdocao);
    }
    //update
    @PutMapping
    public SolicitacaoAdocao update(@PathVariable Long id, @RequestBody SolicitacaoAdocaoRequest solicitacaoAdocao) {
        return solicitacaoAdocaoService.update(id, solicitacaoAdocao);
    }
    //delete
    @DeleteMapping("/deletar/{id}")
    public void delete(@PathVariable Long id){
        solicitacaoAdocaoService.delete(id);
    }
    //read all
    @GetMapping
    public List<SolicitacaoAdocao> findAll(){
        return solicitacaoAdocaoService.readAll();
    }
    //read by id
    @GetMapping("/{id}")
    public SolicitacaoAdocao findyById(@PathVariable Long id){
        return solicitacaoAdocaoService.readById(id);
    }
}
