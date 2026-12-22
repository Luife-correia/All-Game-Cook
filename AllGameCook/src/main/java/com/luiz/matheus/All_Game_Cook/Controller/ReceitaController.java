package com.luiz.matheus.All_Game_Cook.Controller;

import com.luiz.matheus.All_Game_Cook.Dto.Response.ReceitaResponse;
import com.luiz.matheus.All_Game_Cook.Service.ReceitaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/receitas")
public class ReceitaController {

    private final ReceitaService receitaService;

    public ReceitaController(ReceitaService receitaService) {
        this.receitaService = receitaService;
    }

    @GetMapping
    public List<ReceitaResponse> listarTodas(){
        return receitaService.listarTodas();
    }
}
