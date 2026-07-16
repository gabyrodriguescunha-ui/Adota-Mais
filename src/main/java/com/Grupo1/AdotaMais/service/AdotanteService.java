//package com.Grupo1.AdotaMais.service;
//
//
//import com.Grupo1.AdotaMais.exception.ErroDeValidacaoException;
//import com.Grupo1.AdotaMais.exception.RecursoDuplicadoException;
//import com.Grupo1.AdotaMais.exception.RecursoNaoEncontradoException;
//import com.Grupo1.AdotaMais.model.Adotante;
//import com.Grupo1.AdotaMais.model.AdotanteRequest;
//import com.Grupo1.AdotaMais.model.Animal;
//import com.Grupo1.AdotaMais.repository.AdotanteRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class AdotanteService {
//
//    private final AdotanteRepository repository;
//
//    public AdotanteService(AdotanteRepository repository) {
//        this.repository = repository;
//
//    }
//
//    //====================CREATE=======================
//    public Adotante create(AdotanteRequest adotante) {
//        Adotante novoAdotante = new Adotante();
//        novoAdotante.setNome(adotante.getNome());
//        novoAdotante.setCpf(adotante.getCpf());
//        novoAdotante.setTelefone(adotante.getTelefone());
//        novoAdotante.setEmail(adotante.getEmail());
//        novoAdotante.setEndereco(adotante.getEndereco());
//
//        if (adotante.getNome() == null || adotante.getNome().isBlank()) {
//            throw new ErroDeValidacaoException("O nome deve preenchido");
//        }
//
//        if (adotante.getCpf() == null || adotante.getCpf().isBlank()) {
//            throw new ErroDeValidacaoException("o CPF deve ser preenchido");
//        }
//
//        if (adotante.getCpf().length() != 11) {
//            throw new ErroDeValidacaoException("O CPF deve possuir 11 números");
//        }
//
//        if (repository.existsByCpf(adotante.getCpf())) {
//            throw new RecursoDuplicadoException(
//                    "CPF já cadastrado"
//            );
//        }
//
//        if (adotante.getEmail() == null || adotante.getEmail().isBlank()) {
//            throw new ErroDeValidacaoException("O e-mail do adotante deve ser preenchido");
//        }
//
//        if (repository.existsByEmail(adotante.getEmail())) {
//            throw new RecursoDuplicadoException(
//                    "E-mail já cadastrado"
//            );
//        }
//
//        return repository.save(novoAdotante);
//    }
//
//    //======================READ==========================
//    public Adotante readById(long id) {
//        return (Adotante) repository.findByid(id)
//                .orElseThrow(() -> new RecursoNaoEncontradoException("Adotante não encontrado."));
//    }
//
//    public List<Adotante> readAll() {
//        return repository.findAll();
//    }
//
//    // ==================== UPDATE ====================
//public Adotante update(Adotante adotanteAtualizado){
//       Adotante adotante = readById(adotanteAtualizado.getId());
//       adotante.setNome(adotanteAtualizado.getNome());
//       adotante.setCpf(adotanteAtualizado.getCpf());
//       adotante.setTelefone(adotanteAtualizado.getTelefone());
//       adotante.setEmail(adotanteAtualizado.getEmail());
//       adotante.setEndereco(adotanteAtualizado.getEndereco());
//
//       return repository.save(adotante);
//}
//    //===================DELETE============================
//    public void delete (Long id){
//        Adotante adotante = readById(id);
//        repository.delete(adotante);
//    }
//
//}

package com.Grupo1.AdotaMais.service;

import com.Grupo1.AdotaMais.exception.ErroDeValidacaoException;
import com.Grupo1.AdotaMais.exception.RecursoDuplicadoException;
import com.Grupo1.AdotaMais.exception.RecursoNaoEncontradoException;
import com.Grupo1.AdotaMais.model.Adotante;
import com.Grupo1.AdotaMais.model.AdotanteRequest;
import com.Grupo1.AdotaMais.repository.AdotanteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdotanteService {

    private final AdotanteRepository repository;

    public AdotanteService(AdotanteRepository repository) {
        this.repository = repository;
    }

    // ==================== CREATE ====================
    public Adotante create(AdotanteRequest adotante) {

        // ✅ Validações ANTES de criar o objeto
        if (adotante.getNome() == null || adotante.getNome().isBlank()) {
            throw new ErroDeValidacaoException("O nome deve ser preenchido");
        }
        if (adotante.getCpf() == null || adotante.getCpf().isBlank()) {
            throw new ErroDeValidacaoException("O CPF deve ser preenchido");
        }
        if (adotante.getCpf().length() != 11) {
            throw new ErroDeValidacaoException("O CPF deve possuir 11 números");
        }
        if (repository.existsByCpf(adotante.getCpf())) {
            throw new RecursoDuplicadoException("CPF já cadastrado");
        }
        if (adotante.getEmail() == null || adotante.getEmail().isBlank()) {
            throw new ErroDeValidacaoException("O e-mail deve ser preenchido");
        }
        if (repository.existsByEmail(adotante.getEmail())) {
            throw new RecursoDuplicadoException("E-mail já cadastrado");
        }

        // ✅ Agora cria e popula o objeto
        Adotante novoAdotante = new Adotante();
        novoAdotante.setNome(adotante.getNome());
        novoAdotante.setCpf(adotante.getCpf());
        novoAdotante.setTelefone(adotante.getTelefone());
        novoAdotante.setEmail(adotante.getEmail());
        novoAdotante.setEndereco(adotante.getEndereco());

        return repository.save(novoAdotante);
    }

    // ==================== READ ====================
    public Adotante readById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Adotante não encontrado."));
    }

    public List<Adotante> readAll() {
        return repository.findAll();
    }

    // ==================== UPDATE ====================
    // ✅ Alinhado com Controller: recebe id + DTO
    public Adotante update(Long id, AdotanteRequest adotanteAtualizado) {
        Adotante adotante = readById(id);

        // ✅ Validações no update também
        if (adotanteAtualizado.getNome() == null || adotanteAtualizado.getNome().isBlank()) {
            throw new ErroDeValidacaoException("O nome deve ser preenchido");
        }
        if (adotanteAtualizado.getCpf() == null || adotanteAtualizado.getCpf().isBlank()) {
            throw new ErroDeValidacaoException("O CPF deve ser preenchido");
        }
        if (adotanteAtualizado.getCpf().length() != 11) {
            throw new ErroDeValidacaoException("O CPF deve possuir 11 números");
        }
        // ✅ Verifica duplicidade só se o dado for diferente do atual
        if (!adotante.getCpf().equals(adotanteAtualizado.getCpf())
                && repository.existsByCpf(adotanteAtualizado.getCpf())) {
            throw new RecursoDuplicadoException("CPF já cadastrado para outro adotante");
        }
        if (adotanteAtualizado.getEmail() == null || adotanteAtualizado.getEmail().isBlank()) {
            throw new ErroDeValidacaoException("O e-mail deve ser preenchido");
        }
        if (!adotante.getEmail().equals(adotanteAtualizado.getEmail())
                && repository.existsByEmail(adotanteAtualizado.getEmail())) {
            throw new RecursoDuplicadoException("E-mail já cadastrado para outro adotante");
        }

        // ✅ Atualiza os dados
        adotante.setNome(adotanteAtualizado.getNome());
        adotante.setCpf(adotanteAtualizado.getCpf());
        adotante.setTelefone(adotanteAtualizado.getTelefone());
        adotante.setEmail(adotanteAtualizado.getEmail());
        adotante.setEndereco(adotanteAtualizado.getEndereco());

        return repository.save(adotante);
    }

    // ==================== DELETE ====================
    public void delete(Long id) {
        Adotante adotante = readById(id);
        repository.delete(adotante);
    }
}
