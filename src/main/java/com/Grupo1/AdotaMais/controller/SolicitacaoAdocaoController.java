package com.Grupo1.AdotaMais.controller;

import com.Grupo1.AdotaMais.model.*;
import com.Grupo1.AdotaMais.repository.*;
import com.Grupo1.AdotaMais.service.SolicitacaoAdocaoService;
import jakarta.annotation.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map; // Para receber apenas o status
import java.util.Optional;

@RestController
@RequestMapping("/solicitacoes") // ✅ Padroniza o caminho base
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
        try {
            Adotante adotante = new Adotante();
            adotante.setNome(dto.getNomeInteressado());
            adotante.setEmail(dto.getEmail());
            adotante.setTelefone(dto.getTelefone());
            adotante.setCpf(dto.getCpf() == null || dto.getCpf().isBlank() ? "" : dto.getCpf());
            adotanteRepository.save(adotante);

            Animal animal = animalRepository.findById(dto.getAnimalId())
                    .orElseThrow(() -> new RuntimeException("Animal não encontrado! ID: " + dto.getAnimalId()));

            SolicitacaoAdocao solicitacao = new SolicitacaoAdocao();
            solicitacao.setDataSolicitacao(LocalDate.now());
            solicitacao.setStatus("PENDENTE");
            solicitacao.setObservacao(dto.getMotivacao());
            solicitacao.setAnimal(animal);
            solicitacao.setAdotante(adotante);

            SolicitacaoAdocao salva = solicitacaoRepository.save(solicitacao);
            return ResponseEntity.status(HttpStatus.CREATED).body(salva);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }

    // ✅ Listar todas (usado pelo painel admin no JavaFX)
    @GetMapping
    public ResponseEntity<List<SolicitacaoAdocao>> findAll() {
        return ResponseEntity.ok(solicitacaoRepository.findAll());
    }

    // ✅ Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<SolicitacaoAdocao> findById(@PathVariable Long id) {
        return solicitacaoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Atualizar APENAS o status (exatamente o que o JavaFX envia)
    @PutMapping("/{id}")
    public ResponseEntity<SolicitacaoAdocao> atualizarStatus(@PathVariable Long id, @RequestBody Map<String, String> dados) {
        Optional<SolicitacaoAdocao> opt = solicitacaoRepository.findById(id);

        if (opt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        SolicitacaoAdocao solicitacao = opt.get();
        String novoStatus = dados.get("status");

        if (novoStatus != null && !novoStatus.isBlank()) {
            solicitacao.setStatus(novoStatus.toUpperCase());
            solicitacaoRepository.save(solicitacao);
            return ResponseEntity.ok(solicitacao);
        }

        return ResponseEntity.badRequest().build();
    }

    // ✅ Excluir
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!solicitacaoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        solicitacaoAdocaoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ❌ REMOVIDO: Método duplicado de criação que conflitava
}