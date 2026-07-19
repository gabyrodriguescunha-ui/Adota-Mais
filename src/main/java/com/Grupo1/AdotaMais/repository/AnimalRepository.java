//package com.Grupo1.AdotaMais.repository;
//
//import com.Grupo1.AdotaMais.model.Animal;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//@Repository
//
//public interface AnimalRepository extends JpaRepository <Animal,Long> {
//    List<Animal> findByStatus (String status);
//    boolean existsByNome (String nome);
//}

package com.Grupo1.AdotaMais.repository;

import com.Grupo1.AdotaMais.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Long> {

    List<Animal> findByStatus(String status);


}
