package com.Grupo1.AdotaMais.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class AnimalRequest {

        private String nome;
        private String raca;
        private String especime;
        private int idade;
        private String sexo;
        private String porte;
        private String descricao;
        private String status;
        private String localizacao;
        private String fotoURL;
    }

