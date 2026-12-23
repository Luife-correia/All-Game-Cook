package com.luiz.matheus.All_Game_Cook.Dto.Response;

import com.luiz.matheus.All_Game_Cook.Domain.Receita;
import com.luiz.matheus.All_Game_Cook.Enums.Dificuldade;
import com.luiz.matheus.All_Game_Cook.Enums.TipoReceita;

import java.time.LocalDate;
import java.util.List;

public record ReceitaResponse(
        Long id,
        String nome,
        Dificuldade dificuldade,
        TipoReceita tipoReceita,
        List<String> ingredientes,
        String imagem,
        String descricao,
        LocalDate dataCriacao,
        Long jogoId,
        String jogoNome,
        String autorNome
) {
    public static ReceitaResponse from(Receita receita) {
        return new ReceitaResponse(
                receita.getId(),
                receita.getNome(),
                receita.getDificuldade(),
                receita.getTipoReceita(),
                List.copyOf(receita.getIngredientes()),
                receita.getImagem(),
                receita.getDescricao(),
                receita.getDataCriacao(),
                receita.getJogo().getId(),
                receita.getJogo().getNome(),
                receita.getUsuario().getNome()
        );
    }
}
