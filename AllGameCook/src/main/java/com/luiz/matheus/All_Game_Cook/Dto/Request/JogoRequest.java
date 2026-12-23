package com.luiz.matheus.All_Game_Cook.Dto.Request;

import com.luiz.matheus.All_Game_Cook.Domain.Jogo;
import jakarta.validation.constraints.NotBlank;

public record JogoRequest(
        @NotBlank String nome,
        @NotBlank String imagemUrl){

    public Jogo toEntity(){
        return new Jogo(nome, imagemUrl);
    }
}
