package com.luiz.matheus.All_Game_Cook.Dto.Request;

import com.luiz.matheus.All_Game_Cook.Domain.Receita;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record JogoRequest(
        @NotBlank String nome,
        @NotBlank List<Receita> receitas) {}
