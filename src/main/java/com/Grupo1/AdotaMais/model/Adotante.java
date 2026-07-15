package com.Grupo1.AdotaMais.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Adotante")
@Entity

public class Adotante {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private Long id;
    @Column (nullable = false)
    private String nome;
    @Column (nullable = false,unique = true,length = 11)
    private String cpf;
    private String telefone;
    @Column (nullable = false, unique = true)
    private String email;
    private String endereco;
}
