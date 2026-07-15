package com.Grupo1.AdotaMais.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitacaoAdocaoRequest {

    private LocalDate dataSolicitacao;
    private String status;
    private String observacao;

    private Long animalId;
    private Long adotanteId;

}
