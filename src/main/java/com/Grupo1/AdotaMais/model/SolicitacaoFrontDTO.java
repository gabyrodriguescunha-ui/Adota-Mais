package com.Grupo1.AdotaMais.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitacaoFrontDTO {
    private String nomeInteressado;
    private String email;
    private String telefone;
    private String motivacao;
    private Long animalId;
    private String nomeAnimal;
    private String cpf;
}