package com.luiz.matheus.All_Game_Cook.Dto.Response;

import com.luiz.matheus.All_Game_Cook.Domain.Jogo;

public record JogoResponse(
        Long id,
        String nome,
        String imagemUrl
) {
    public static JogoResponse from(Jogo jogo) {
        return new JogoResponse(
                jogo.getId(),
                jogo.getNome(),
                jogo.getImagemUrl()
        );
    }
}
