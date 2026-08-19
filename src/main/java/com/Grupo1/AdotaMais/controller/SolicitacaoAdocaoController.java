package com.Grupo1.AdotaMais.controller;

import com.Grupo1.AdotaMais.model.*;
import com.Grupo1.AdotaMais.repository.*;
import com.Grupo1.AdotaMais.service.SolicitacaoAdocaoService;
import jakarta.annotation.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map; // Para receber apenas o status
import java.util.Optional;

@RestController
@RequestMapping("/solicitacao") // ✅ Padroniza o caminho base
public class SolicitacaoAdocaoController {

    private final SolicitacaoAdocaoService solicitacaoAdocaoService;
    private final AdotanteRepository adotanteRepository;
    private final AnimalRepository animalRepository;
    private final SolicitacaoAdocaoRepository solicitacaoRepository;

    public SolicitacaoAdocaoController(
            SolicitacaoAdocaoService solicitacaoAdocaoService,
            AdotanteRepository adotanteRepository,
            AnimalRepository animalRepository,
            SolicitacaoAdocaoRepository solicitacaoRepository // ✅ Mantido aqui
    ) {
        this.solicitacaoAdocaoService = solicitacaoAdocaoService;
        this.adotanteRepository = adotanteRepository;
        this.animalRepository = animalRepository;
        this.solicitacaoRepository = solicitacaoRepository; // ✅ Atribuição correta
    }

    // ✅ Criação de solicitação (usada pelo formulário do site/app)
    @PostMapping
    public ResponseEntity<?> criarSolicitacao(@RequestBody SolicitacaoFrontDTO dto) {

        String cpfLimpo = dto.getCpf() == null
                ? ""
                : dto.getCpf().replaceAll("[^0-9]", "");


        Adotante adotante = null;

        if (!cpfLimpo.isBlank()) {
            adotante = adotanteRepository.findByCpf(cpfLimpo).orElse(null);
        }

        if (adotante == null && dto.getEmail() != null && !dto.getEmail().isBlank()) {
            adotante = adotanteRepository.findByEmail(dto.getEmail()).orElse(null);
        }

        if (adotante == null) {
            Adotante novo = new Adotante();
            novo.setNome(dto.getNomeInteressado());
            novo.setEmail(dto.getEmail());
            novo.setTelefone(dto.getTelefone());
            novo.setCpf(cpfLimpo.isBlank() ? null : cpfLimpo);
            adotante = adotanteRepository.save(novo);
        }


        SolicitacaoAdocaoRequest request = new SolicitacaoAdocaoRequest();
        request.setAnimalId(dto.getAnimalId());
        request.setAdotanteId(adotante.getId());
        request.setObservacao(dto.getMotivacao());

        SolicitacaoAdocao salva = solicitacaoAdocaoService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }


    @GetMapping
    public ResponseEntity<List<SolicitacaoAdocao>> findAll() {
        return ResponseEntity.ok(solicitacaoRepository.findAll());
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<SolicitacaoAdocao> findById(@PathVariable Long id) {
        return solicitacaoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<SolicitacaoAdocao> atualizarStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> dados) {

        Optional<SolicitacaoAdocao> opt =
                solicitacaoRepository.findById(id);

        if (opt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        SolicitacaoAdocao solicitacao = opt.get();

        String novoStatus = dados.get("status");

        if (novoStatus == null || novoStatus.isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        novoStatus = novoStatus.toUpperCase();

        // Atualiza a solicitação
        solicitacao.setStatus(novoStatus);

        // Se a solicitação foi aprovada o animal também passa a ser ADOTADO.

        if ("APROVADA".equals(novoStatus)) {

            Animal animal = solicitacao.getAnimal();

            if (animal != null) {

                animal.setStatus("ADOTADO");

                animalRepository.save(animal);
            }
        }

        solicitacaoRepository.save(solicitacao);

        return ResponseEntity.ok(solicitacao);
    }

    // Excluir
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!solicitacaoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        solicitacaoAdocaoService.delete(id);
        return ResponseEntity.noContent().build();
    }

}