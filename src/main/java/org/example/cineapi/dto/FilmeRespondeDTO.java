package org.example.cineapi.dto;

public record FilmeRespondeDTO(
        Long idFilme,
        String titulo,
        String diretor,
        Integer nota
) {}
