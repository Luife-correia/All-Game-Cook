package com.luiz.matheus.All_Game_Cook.Service;

import com.luiz.matheus.All_Game_Cook.Dto.Response.ReceitaResponse;
import com.luiz.matheus.All_Game_Cook.Repository.ReceitaRepository;

import java.util.List;

public class ReceitaService {
    private final ReceitaRepository receitaRepository;

    public ReceitaService(ReceitaRepository receitaRepository) {
        this.receitaRepository = receitaRepository;
    }

    public List<ReceitaResponse> listarTodas() {
        return receitaRepository.findAll()
                .stream()
                .map(ReceitaResponse::from)
                .toList();
    }

}
