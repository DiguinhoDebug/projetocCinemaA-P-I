package org.example.cineapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Filme {

    @Id//Não define que tá criando um ID, mas sim uma chave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)//cada novo registro vai ter um id novo
    private Long idFilme ;

    private String titulo;

    private String genero;

    private String diretor;

    private Integer ano;

    private Integer duracao;

    private Integer nota;

    public Filme(){}



}
