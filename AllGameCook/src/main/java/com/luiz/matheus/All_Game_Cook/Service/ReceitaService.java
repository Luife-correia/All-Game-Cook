package com.luiz.matheus.All_Game_Cook.Service;

import com.luiz.matheus.All_Game_Cook.Domain.Receita;
import com.luiz.matheus.All_Game_Cook.Domain.Usuario;
import com.luiz.matheus.All_Game_Cook.Dto.Request.ReceitaRequest;
import com.luiz.matheus.All_Game_Cook.Dto.Response.ReceitaResponse;
import com.luiz.matheus.All_Game_Cook.Repository.ReceitaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import javax.management.openmbean.InvalidKeyException;
import javax.xml.stream.events.EntityDeclaration;
import java.util.List;

@Service
public class ReceitaService {
    private final ReceitaRepository receitaRepository;

    public ReceitaService(ReceitaRepository receitaRepository) {
        this.receitaRepository = receitaRepository;
    }

    public ReceitaResponse buscarPorId(Long id){
        Receita receita = receitaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Receita não encontrada: "+ id
                ));

        return ReceitaResponse.from(receita);
    }

    public List<ReceitaResponse> listarTodas() {
        return receitaRepository.findAll()
                .stream()
                .map(ReceitaResponse::from)
                .toList();
    }
}
