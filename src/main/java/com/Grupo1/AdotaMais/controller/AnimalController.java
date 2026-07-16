//package com.Grupo1.AdotaMais.controller;
//
//import com.Grupo1.AdotaMais.model.Animal;
//import com.Grupo1.AdotaMais.model.AnimalRequest;
//import com.Grupo1.AdotaMais.service.AnimalService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/animal")
//public class AnimalController {
//
//    private AnimalService animalService;
//
//    public AnimalController(AnimalService animalService) {
//        this.animalService = animalService;
//    }
//
//    //create
//    @PostMapping
//    public Animal create(@RequestBody AnimalRequest animal) {
//        return animalService.create(animal);
//    }
//
//    //update
//    @PutMapping
//    public Animal update(@RequestBody Animal animal){
//        return animalService.update(animal);
//
//    }
//
//    //delete
//    @DeleteMapping("/deletar/{id}")
//    public void delete(@PathVariable Long id){
//        animalService.delete(id);
//    }
//    //read all
//    @GetMapping
//    public List<Animal> findAll(){
//        return animalService.readAll();
//    }
//    //read by id
//    @GetMapping("/{id}")
//    public Animal findById(@PathVariable Long id){
//        return animalService.readById(id);
//    }
//}

package com.Grupo1.AdotaMais.controller;

import com.Grupo1.AdotaMais.model.Animal;
import com.Grupo1.AdotaMais.model.AnimalRequest;
import com.Grupo1.AdotaMais.service.AnimalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/animal")
public class AnimalController {

    private final AnimalService animalService;

    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    @PostMapping
    public ResponseEntity<Animal> create(@RequestBody AnimalRequest animal) {
        Animal salvo = animalService.create(animal);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Animal> update(
            @PathVariable Long id,
            @RequestBody AnimalRequest animal){
        return ResponseEntity.ok(animalService.update(id, animal));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        animalService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<Animal> findAll(){
        return animalService.readAll();
    }

    @GetMapping("/{id}")
    public Animal findById(@PathVariable Long id){
        return animalService.readById(id);
    }
}