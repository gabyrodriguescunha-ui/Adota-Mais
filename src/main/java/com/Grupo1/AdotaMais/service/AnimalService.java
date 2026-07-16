//package com.Grupo1.AdotaMais.service;
//
//import com.Grupo1.AdotaMais.exception.ErroDeValidacaoException;
//import com.Grupo1.AdotaMais.exception.RecursoNaoEncontradoException;
//import com.Grupo1.AdotaMais.model.Animal;
//import com.Grupo1.AdotaMais.model.AnimalRequest;
//import com.Grupo1.AdotaMais.repository.AnimalRepository;
//import com.Grupo1.AdotaMais.repository.SolicitacaoAdocaoRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//
//public class AnimalService {
//    @Autowired
//    private final AnimalRepository repository;
//
//    public AnimalService (AnimalRepository repository){
//        this.repository = repository;
//
//    }
//
//    //====================CREATE=======================
//    public Animal create (AnimalRequest animal){
//        Animal novoAnimal = new Animal();
//        novoAnimal.setNome(animal.getNome());
//        novoAnimal.setRaca(animal.getRaca());
//        novoAnimal.setEspecie(animal.getEspecie());
//        novoAnimal.setIdade(animal.getIdade());
//        novoAnimal.setSexo(animal.getSexo());
//        novoAnimal.setPorte(animal.getPorte());
//        novoAnimal.setDescricao(animal.getDescricao());
//        novoAnimal.setStatus(animal.getStatus());
//        novoAnimal.setLocalizacao(animal.getLocalizacao());
//        novoAnimal.setFotoURL(animal.getFotoURL());
//
//        if (animal.getNome() == null || animal.getNome().isBlank()){
//            throw new ErroDeValidacaoException("O nome do animal deve ser preenchido");
//        }
//        if (repository.existsByNome(animal.getNome())) {
//            throw new RecursoNaoEncontradoException("Nome já cadastrado");
//        }
//        if (animal.getEspecie() == null || animal.getEspecie().isBlank()) {
//            throw new ErroDeValidacaoException("A espécie do animal deve ser preenchida");
//        }
//        if (animal.getIdade()<0) {
//            throw new ErroDeValidacaoException("A idade do animal não pode ser negativa");
//        }
//        return repository.save(novoAnimal);
//        }
//    //======================READ==========================
//    public Animal readById(Long id) {
//        return repository.findById(id)
//                .orElseThrow(() -> new RecursoNaoEncontradoException("Animal não encontrado."));}
//
//        public List<Animal> readAll() {return repository.findAll();}
//
//    //=====================UPDATE========================
//        public Animal update (Animal animalAtualizado){
//        Animal animal = readById(animalAtualizado.getId());
//        animal.setNome(animalAtualizado.getNome());
//        animal.setRaca(animalAtualizado.getRaca());
//        animal.setEspecie(animalAtualizado.getEspecie());
//        animal.setIdade(animalAtualizado.getIdade());
//        animal.setSexo(animalAtualizado.getSexo());
//        animal.setPorte(animalAtualizado.getPorte());
//        animal.setDescricao(animalAtualizado.getDescricao());
//        animal.setStatus(animalAtualizado.getStatus());
//        animal.setLocalizacao(animalAtualizado.getLocalizacao());
//        animal.setFotoURL(animalAtualizado.getFotoURL());
//
//        return repository.save(animal);
//        }
//    //===================DELETE============================
//    public void delete (Long id){
//        Animal animal = readById(id);
//        repository.delete(animal);
//    }
//
//    }

package com.Grupo1.AdotaMais.service;

import com.Grupo1.AdotaMais.exception.ErroDeValidacaoException;
import com.Grupo1.AdotaMais.exception.RecursoNaoEncontradoException;
import com.Grupo1.AdotaMais.model.Animal;
import com.Grupo1.AdotaMais.model.AnimalRequest;
import com.Grupo1.AdotaMais.repository.AnimalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalService {

    private final AnimalRepository repository;

    public AnimalService(AnimalRepository repository) {
        this.repository = repository;
    }

    // ==================== CREATE ====================
    public Animal create(AnimalRequest animal) {

        // ✅ Validações ANTES de criar o objeto
        if (animal.getNome() == null || animal.getNome().isBlank()) {
            throw new ErroDeValidacaoException("O nome do animal deve ser preenchido");
        }
        if (animal.getEspecie() == null || animal.getEspecie().isBlank()) {
            throw new ErroDeValidacaoException("A espécie do animal deve ser preenchida");
        }
        if (animal.getIdade() < 0) {
            throw new ErroDeValidacaoException("A idade do animal não pode ser negativa");
        }

        // ✅ Cria e popula objeto
        Animal novoAnimal = new Animal();
        novoAnimal.setNome(animal.getNome());
        novoAnimal.setRaca(animal.getRaca());
        novoAnimal.setEspecie(animal.getEspecie());
        novoAnimal.setIdade(animal.getIdade());
        novoAnimal.setSexo(animal.getSexo());
        novoAnimal.setPorte(animal.getPorte());
        novoAnimal.setDescricao(animal.getDescricao());
        novoAnimal.setStatus(animal.getStatus());
        novoAnimal.setLocalizacao(animal.getLocalizacao());
        novoAnimal.setFotoURL(animal.getFotoURL());

        return repository.save(novoAnimal);
    }

    // ==================== READ ====================
    public Animal readById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Animal não encontrado."));
    }

    public List<Animal> readAll() {
        return repository.findAll();
    }

    // ==================== UPDATE ====================
    public Animal update(Long id, AnimalRequest animalAtualizado) {
        Animal animal = readById(id);

        // ✅ Validações no update
        if (animalAtualizado.getNome() == null || animalAtualizado.getNome().isBlank()) {
            throw new ErroDeValidacaoException("O nome do animal deve ser preenchido");
        }
        if (animalAtualizado.getEspecie() == null || animalAtualizado.getEspecie().isBlank()) {
            throw new ErroDeValidacaoException("A espécie do animal deve ser preenchida");
        }
        if (animalAtualizado.getIdade() < 0) {
            throw new ErroDeValidacaoException("A idade do animal não pode ser negativa");
        }

        // ✅ Atualiza dados
        animal.setNome(animalAtualizado.getNome());
        animal.setRaca(animalAtualizado.getRaca());
        animal.setEspecie(animalAtualizado.getEspecie());
        animal.setIdade(animalAtualizado.getIdade());
        animal.setSexo(animalAtualizado.getSexo());
        animal.setPorte(animalAtualizado.getPorte());
        animal.setDescricao(animalAtualizado.getDescricao());
        animal.setStatus(animalAtualizado.getStatus());
        animal.setLocalizacao(animalAtualizado.getLocalizacao());
        animal.setFotoURL(animalAtualizado.getFotoURL());

        return repository.save(animal);
    }

    // ==================== DELETE ====================
    public void delete(Long id) {
        Animal animal = readById(id);
        repository.delete(animal);
    }
}
