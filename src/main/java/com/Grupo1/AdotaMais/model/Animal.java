package com.Grupo1.AdotaMais.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity

public class Animal {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private Long Id;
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
