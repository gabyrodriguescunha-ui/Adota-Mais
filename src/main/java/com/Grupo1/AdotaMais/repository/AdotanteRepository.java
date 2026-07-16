//package com.Grupo1.AdotaMais.repository;
//
//import com.Grupo1.AdotaMais.model.Adotante;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import java.util.Optional;
//
//@Repository
//
//public interface AdotanteRepository extends JpaRepository <Adotante,Long> {
//    Optional<Adotante> findByCpf(String cpf);
//    boolean existsByNome (String nome);
//    boolean existsByCpf(String cpf);
//    boolean existsByEmail(String email);
//    Optional<Object> findByid(long id);
//}

package com.Grupo1.AdotaMais.repository;

import com.Grupo1.AdotaMais.model.Adotante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdotanteRepository extends JpaRepository<Adotante, Long> {

    Optional<Adotante> findByCpf(String cpf);
    boolean existsByCpf(String cpf);
    boolean existsByEmail(String email);

    // ❌ Removido: existsByNome (não é regra de negócio válida)
    // ❌ Removido: findByid (já existe findById nativo do JpaRepository)
}
