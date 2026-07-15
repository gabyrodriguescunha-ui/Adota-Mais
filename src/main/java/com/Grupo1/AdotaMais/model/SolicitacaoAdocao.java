package com.Grupo1.AdotaMais.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table (name = "SolicitacaoAdocao")
@Entity

public class SolicitacaoAdocao {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private Long id;
    @Column (name = "dataSolicitacao",nullable = false)
    private LocalDate dataSolicitacao;
    @Column(nullable = false)
    private String status;
    private String observacao;
    @ManyToOne
    @JoinColumn (name = "animalId", nullable = false)
    private Animal animal;
    @ManyToOne
    @JoinColumn (name = "adotanteId", nullable = false)
    private Adotante adotante;
}
