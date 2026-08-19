
package com.Grupo1.AdotaMais.repository;

import com.Grupo1.AdotaMais.model.Adotante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdotanteRepository extends JpaRepository<Adotante, Long> {

    Optional<Adotante> findByCpf(String cpf);

    Optional<Adotante> findByEmail(String email);

    boolean existsByCpf(String cpf);

    boolean existsByEmail(String email);
}

