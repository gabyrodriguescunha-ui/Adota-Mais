//package com.Grupo1.AdotaMais.repository;
//
//import com.Grupo1.AdotaMais.model.SolicitacaoAdocao;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import java.time.LocalDate;
//
//@Repository
//
//public interface SolicitacaoAdocaoRepository extends JpaRepository <SolicitacaoAdocao, Long> {
//
//    boolean existsByAnimalIdAndAdotanteId(Long animalId, Long adotanteId);
//
//}

package com.Grupo1.AdotaMais.repository;

import com.Grupo1.AdotaMais.model.SolicitacaoAdocao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitacaoAdocaoRepository extends JpaRepository<SolicitacaoAdocao, Long> {

    boolean existsByAnimalIdAndAdotanteId(Long animalId, Long adotanteId);

}