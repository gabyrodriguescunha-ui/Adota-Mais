package com.Grupo1.AdotaMais.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class AdotanteRequest {

        private String nome;
        private String cpf;
        private String telefone;
        private String email;
        private String endereco;
    }


