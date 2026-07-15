package com.Grupo1.AdotaMais.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table (name = "Animal")
@Entity

public class Animal {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private Long Id;
    @Column(nullable = false)
    private String nome;
    private String raca;
    @Column(nullable = false)
    private String especime;
    private int idade;
    private String sexo;
    private String porte;
    @Column(columnDefinition = "TEXTO")
    private String descricao;
    private String status;
    private String localizacao;
    @Column(name = "fotoUrl")
    private String fotoURL;
}
