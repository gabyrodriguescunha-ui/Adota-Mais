//package com.Grupo1.AdotaMais.service;
//
//import com.Grupo1.AdotaMais.exception.ErroDeValidacaoException;
//import com.Grupo1.AdotaMais.exception.RecursoDuplicadoException;
//import com.Grupo1.AdotaMais.exception.RecursoNaoEncontradoException;
//import com.Grupo1.AdotaMais.model.Adotante;
//import com.Grupo1.AdotaMais.model.Animal;
//import com.Grupo1.AdotaMais.model.SolicitacaoAdocao;
//import com.Grupo1.AdotaMais.model.SolicitacaoAdocaoRequest;
//import com.Grupo1.AdotaMais.repository.AdotanteRepository;
//import com.Grupo1.AdotaMais.repository.AnimalRepository;
//import com.Grupo1.AdotaMais.repository.SolicitacaoAdocaoRepository;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDate;
//import java.util.List;
//
//@Service
//public class SolicitacaoAdocaoService {
//    // Repository da própria solicitação.
//    private final SolicitacaoAdocaoRepository repository;
//    // Repository do Animal. Recebe o ID do animal
//    private final AnimalRepository animalRepository;
//    //Repository do Adotante. Recebe o ID do adotante
//    private final AdotanteRepository adotanteRepository;
//
//    public SolicitacaoAdocaoService(SolicitacaoAdocaoRepository repository,
//                                    AnimalRepository animalRepository,
//                                    AdotanteRepository adotanteRepository)
//
//    {
//        this.repository = repository;
//        this.animalRepository = animalRepository;
//        this.adotanteRepository = adotanteRepository;
//
//    }
//
//    // ==================== CREATE ====================
//    public SolicitacaoAdocao create(SolicitacaoAdocaoRequest solicitacao) {
//
//    // Verifica se o ID do animal foi informado.
//        if (solicitacao.getAnimalId() == null) {
//            throw new ErroDeValidacaoException("O ID do animal deve ser informado.");
//        }
//
//        // verifica se o id do adotante foi informado.
//        if (solicitacao.getAdotanteId() == null) {
//            throw new ErroDeValidacaoException("O ID do adotante deve ser informado.");
//        }
//    // busca o animal no banco pelo id
//        Animal animal = animalRepository.findById(solicitacao.getAnimalId()).orElseThrow(() ->
//                        new RecursoNaoEncontradoException("Animal não encontrado.")
//                );
//    // busca o adotante
//        Adotante adotante = adotanteRepository.findById(solicitacao.getAdotanteId()).orElseThrow(() ->
//                        new RecursoNaoEncontradoException("Adotante não encontrado."));
//
//    // verifica se o adotante ja solicitou esse animal
//        if (repository.existsByAnimalIdAndAdotanteId(
//                solicitacao.getAnimalId(),
//                solicitacao.getAdotanteId()))
//        {
//            throw new RecursoDuplicadoException("Este adotante já possui uma solicitação para este animal.");
//        }
//    // cria a nova solicitacao
//        SolicitacaoAdocao novaSolicitacao = new SolicitacaoAdocao();
//
//    // se na data nao for enviada, usa a data atual
//        if (solicitacao.getDataSolicitacao() == null) {
//            novaSolicitacao.setDataSolicitacao(LocalDate.now());
//        } else {
//            novaSolicitacao.setDataSolicitacao(
//                    solicitacao.getDataSolicitacao()
//            );
//        }
//    // se o status nao for enviado, define como pendente
//        if (solicitacao.getStatus() == null ||
//                solicitacao.getStatus().isBlank()) {
//            novaSolicitacao.setStatus("PENDENTE");
//        } else {
//            novaSolicitacao.setStatus(solicitacao.getStatus());
//        }
//
//        // Preenche a observação
//        novaSolicitacao.setObservacao(solicitacao.getObservacao());
//
//        // Relaciona a solicitação ao animal
//        novaSolicitacao.setAnimal(animal);
//
//        // Relaciona a solicitação ao adotante
//        novaSolicitacao.setAdotante(adotante);
//
//        return repository.save(novaSolicitacao);
//    }
//
//    // ==================== READ ====================
//
//    public SolicitacaoAdocao readById(Long id) {
//        return repository.findById(id)
//                .orElseThrow(() -> new RecursoNaoEncontradoException("Solicitação de adoção não encontrada."));
//    }
//
//    public List<SolicitacaoAdocao> readAll() {
//        return repository.findAll();
//    }
//
//    // ==================== UPDATE ====================
//
//    public SolicitacaoAdocao update(Long id, SolicitacaoAdocaoRequest solicitacaoAtualizada) {
//        SolicitacaoAdocao solicitacao = readById(id);
//
//        // Valida se o ID do animal foi informado
//        if (solicitacaoAtualizada.getAnimalId() == null) {
//            throw new ErroDeValidacaoException("O ID do animal deve ser informado.");
//        }
//
//        // Valida se o ID do adotante foi informado
//        if (solicitacaoAtualizada.getAdotanteId() == null) {
//            throw new ErroDeValidacaoException("O ID do adotante deve ser informado.");
//        }
//
//        // Busca o animal informado
//        Animal animal = animalRepository
//                .findById(solicitacaoAtualizada.getAnimalId())
//                .orElseThrow(() -> new RecursoNaoEncontradoException("Animal não encontrado."));
//
//        // Busca o adotante informado
//        Adotante adotante = adotanteRepository
//                .findById(solicitacaoAtualizada.getAdotanteId())
//                .orElseThrow(() -> new RecursoNaoEncontradoException("Adotante não encontrado."));
//
//        // Atualiza os dados da solicitação
//        solicitacao.setDataSolicitacao(solicitacaoAtualizada.getDataSolicitacao());
//        solicitacao.setStatus(solicitacaoAtualizada.getStatus());
//        solicitacao.setObservacao(solicitacaoAtualizada.getObservacao());
//        solicitacao.setAnimal(animal);
//        solicitacao.setAdotante(adotante);
//
//        // Salva as alterações
//        return repository.save(solicitacao);
//    }
//
//    // ==================== DELETE ====================
//
//    public void delete(Long id) {
//        SolicitacaoAdocao solicitacao = readById(id);
//        repository.delete(solicitacao);
//    }
//}

package com.Grupo1.AdotaMais.service;

import com.Grupo1.AdotaMais.exception.ErroDeValidacaoException;
import com.Grupo1.AdotaMais.exception.RecursoDuplicadoException;
import com.Grupo1.AdotaMais.exception.RecursoNaoEncontradoException;
import com.Grupo1.AdotaMais.model.Adotante;
import com.Grupo1.AdotaMais.model.Animal;
import com.Grupo1.AdotaMais.model.SolicitacaoAdocao;
import com.Grupo1.AdotaMais.model.SolicitacaoAdocaoRequest;
import com.Grupo1.AdotaMais.repository.AdotanteRepository;
import com.Grupo1.AdotaMais.repository.AnimalRepository;
import com.Grupo1.AdotaMais.repository.SolicitacaoAdocaoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SolicitacaoAdocaoService {

    private final SolicitacaoAdocaoRepository repository;
    private final AnimalRepository animalRepository;
    private final AdotanteRepository adotanteRepository;

    public SolicitacaoAdocaoService(SolicitacaoAdocaoRepository repository,
                                    AnimalRepository animalRepository,
                                    AdotanteRepository adotanteRepository) {
        this.repository = repository;
        this.animalRepository = animalRepository;
        this.adotanteRepository = adotanteRepository;
    }

    // ==================== CREATE ====================
    public SolicitacaoAdocao create(SolicitacaoAdocaoRequest solicitacao) {

        if (solicitacao.getAnimalId() == null) {
            throw new ErroDeValidacaoException("O ID do animal deve ser informado.");
        }
        if (solicitacao.getAdotanteId() == null) {
            throw new ErroDeValidacaoException("O ID do adotante deve ser informado.");
        }

        Animal animal = animalRepository.findById(solicitacao.getAnimalId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Animal não encontrado."));

        Adotante adotante = adotanteRepository.findById(solicitacao.getAdotanteId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Adotante não encontrado."));

        // ✅ Verifica duplicidade
        if (repository.existsByAnimalIdAndAdotanteId(solicitacao.getAnimalId(), solicitacao.getAdotanteId())) {
            throw new RecursoDuplicadoException("Este adotante já possui uma solicitação para este animal.");
        }

        // ✅ Regra de negócio: só permite solicitar animais disponíveis
        if (!"DISPONIVEL".equalsIgnoreCase(animal.getStatus())) {
            throw new ErroDeValidacaoException("Este animal não está disponível para adoção.");
        }

        SolicitacaoAdocao novaSolicitacao = new SolicitacaoAdocao();
        novaSolicitacao.setDataSolicitacao(solicitacao.getDataSolicitacao() != null ? solicitacao.getDataSolicitacao() : LocalDate.now());
        novaSolicitacao.setStatus(solicitacao.getStatus() != null && !solicitacao.getStatus().isBlank() ? solicitacao.getStatus() : "PENDENTE");
        novaSolicitacao.setObservacao(solicitacao.getObservacao());
        novaSolicitacao.setAnimal(animal);
        novaSolicitacao.setAdotante(adotante);

        return repository.save(novaSolicitacao);
    }

    // ==================== READ ====================
    public SolicitacaoAdocao readById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Solicitação de adoção não encontrada."));
    }

    public List<SolicitacaoAdocao> readAll() {
        return repository.findAll();
    }

    // ==================== UPDATE ====================
    public SolicitacaoAdocao update(Long id, SolicitacaoAdocaoRequest solicitacaoAtualizada) {
        SolicitacaoAdocao solicitacao = readById(id);

        if (solicitacaoAtualizada.getAnimalId() == null) {
            throw new ErroDeValidacaoException("O ID do animal deve ser informado.");
        }
        if (solicitacaoAtualizada.getAdotanteId() == null) {
            throw new ErroDeValidacaoException("O ID do adotante deve ser informado.");
        }

        Animal animal = animalRepository.findById(solicitacaoAtualizada.getAnimalId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Animal não encontrado."));

        Adotante adotante = adotanteRepository.findById(solicitacaoAtualizada.getAdotanteId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Adotante não encontrado."));

        // ✅ Verifica duplicidade APENAS se trocou animal ou adotante
        if (!solicitacao.getAnimal().getId().equals(solicitacaoAtualizada.getAnimalId())
                || !solicitacao.getAdotante().getId().equals(solicitacaoAtualizada.getAdotanteId())) {
            if (repository.existsByAnimalIdAndAdotanteId(solicitacaoAtualizada.getAnimalId(), solicitacaoAtualizada.getAdotanteId())) {
                throw new RecursoDuplicadoException("Este adotante já possui uma solicitação para este animal.");
            }
        }

        solicitacao.setDataSolicitacao(solicitacaoAtualizada.getDataSolicitacao() != null ? solicitacaoAtualizada.getDataSolicitacao() : solicitacao.getDataSolicitacao());
        solicitacao.setStatus(solicitacaoAtualizada.getStatus() != null && !solicitacaoAtualizada.getStatus().isBlank() ? solicitacaoAtualizada.getStatus() : solicitacao.getStatus());
        solicitacao.setObservacao(solicitacaoAtualizada.getObservacao());
        solicitacao.setAnimal(animal);
        solicitacao.setAdotante(adotante);

        return repository.save(solicitacao);
    }

    // ==================== DELETE ====================
    public void delete(Long id) {
        SolicitacaoAdocao solicitacao = readById(id);
        repository.delete(solicitacao);
    }
}