package org.example.cineapi.dto;

import jakarta.validation.constraints.*;
import org.aspectj.bridge.Message;

public record FilmeRequestDTO(
        @NotBlank(message = "Preecha o título!")
        String titulo,

        @NotBlank(message = "Preencha o gênero!")
        String genero,

        @NotBlank(message = "Preecnha o diretor!")
        String diretor,

        @Min(value = 1985, message = "Tente outro ano!")
        @Max(value = 2026, message = "Tente outro ano!")
        @NotNull(message = "Preencha o ano!")
        Integer ano,

        @Positive(message = "Inválido")
        @NotBlank(message = "Preencha a duração!")
        Integer duracao,

        @Positive(message = "Nota tem que ser positivo!")
        @NotNull(message = "Preencha a nota!")
        @Max(5)
        @Min(0)
        Integer nota
) {} //estamos criando uma caixinha e colocando ela dentro do banco via API
//diferente de antes que estavamos colocando diretamente
//basicamente uma medida de segurança
