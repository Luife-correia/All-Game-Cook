package com.luiz.matheus.All_Game_Cook.Dto.Request;

import com.luiz.matheus.All_Game_Cook.Enums.Dificuldade;
import com.luiz.matheus.All_Game_Cook.Enums.TipoReceita;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record ReceitaRequest(
        @NotBlank String nome,
        @NotNull Dificuldade dificuldade,
        @NotNull TipoReceita tipoReceita,
        @NotEmpty List<@NotBlank String> ingredientes,
        @NotBlank String imagem,
        @NotBlank String descricao,
        @NotNull @Positive Long jogoId) {}
