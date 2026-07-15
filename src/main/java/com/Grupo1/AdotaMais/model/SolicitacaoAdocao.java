package com.Grupo1.AdotaMais.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@Entity

public class SolicitacaoAdocao {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private Long id;
    private LocalDate dataSolicitacao;
    private String status;
    private String observacao;
    private Long animalId;
    private Long adotanteId;
}
