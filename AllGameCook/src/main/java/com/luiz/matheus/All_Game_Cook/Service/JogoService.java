package com.luiz.matheus.All_Game_Cook.Service;

import com.luiz.matheus.All_Game_Cook.Domain.Jogo;
import com.luiz.matheus.All_Game_Cook.Dto.Request.JogoRequest;
import com.luiz.matheus.All_Game_Cook.Dto.Response.JogoResponse;
import com.luiz.matheus.All_Game_Cook.Repository.JogoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JogoService {

    private final JogoRepository jogoRepository;

    public JogoService(JogoRepository jogoRepository){
        this.jogoRepository = jogoRepository;
    }

    public JogoResponse salvar(JogoRequest jogoRequest){
        return JogoResponse.from(jogoRepository.save(jogoRequest.toEntity()));
    }

    public List<JogoResponse> listarTodos(){
        List<Jogo> jogos;
        jogos = jogoRepository.findAll();

        return jogos.stream().map(JogoResponse::from).toList();
    }

    public Jogo buscarPorId(Long id){
        return jogoRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Jogo não encontrado"));
    }

    public JogoResponse atualizar(Long id, JogoRequest jogoAtualizado){
        Jogo jogoAtual = buscarPorId(id);

        jogoAtual.setNome(jogoAtualizado.nome());
        jogoAtual.setImagemUrl(jogoAtualizado.imagemUrl());

        return JogoResponse.from(jogoRepository.save(jogoAtual));
    }

    public void deletar(Long id){
        buscarPorId(id);
        jogoRepository.deleteById(id);
    }
}
