package com.luiz.matheus.All_Game_Cook.Domain;


import com.luiz.matheus.All_Game_Cook.Enums.Dificuldade;
import com.luiz.matheus.All_Game_Cook.Enums.Role;
import com.luiz.matheus.All_Game_Cook.Enums.TipoReceita;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Receitas")

public class Receita {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;

    @Column(nullable = false)
    String nome;

    @Enumerated(EnumType.STRING)
    private Dificuldade dificuldade;

    @Enumerated(EnumType.STRING)
    private TipoReceita tipoReceita;

    @ElementCollection
    private List<String> ingredientes = new ArrayList<>();

    @Column(nullable = false)
    String imagem;

    @Column(nullable = false)
    String descricao;

    @Column(nullable = false)
    LocalDate dataCriacao;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "jogo_id", nullable = false)
    private Jogo jogo;

    // Executa esse método automaticamente antes de inserir o usuário no banco.
    @PrePersist
    public void prePersist() {
        LocalDate agora = LocalDate.now();
        this.dataCriacao = agora;
    }

    public Receita() {
    }

    public Receita(String nome, Dificuldade dificuldade, TipoReceita tipoReceita, List<String> ingredientes, String imagem, String descricao, LocalDate dataCriacao, Usuario usuario, Jogo jogo) {
        this.nome = nome;
        this.dificuldade = dificuldade;
        this.tipoReceita = tipoReceita;
        this.ingredientes = ingredientes;
        this.imagem = imagem;
        this.descricao = descricao;
        this.dataCriacao = dataCriacao;
        this.usuario = usuario;
        this.jogo = jogo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Dificuldade getDificuldade() {
        return dificuldade;
    }

    public void setDificuldade(Dificuldade dificuldade) {
        this.dificuldade = dificuldade;
    }

    public TipoReceita getTipoReceita() {
        return tipoReceita;
    }

    public void setTipoReceita(TipoReceita tipoReceita) {
        this.tipoReceita = tipoReceita;
    }

    public List<String> getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(List<String> ingredientes) {
        this.ingredientes = ingredientes;
    }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Jogo getJogo() {
        return jogo;
    }

    public void setJogo(Jogo jogo) {
        this.jogo = jogo;
    }
}

