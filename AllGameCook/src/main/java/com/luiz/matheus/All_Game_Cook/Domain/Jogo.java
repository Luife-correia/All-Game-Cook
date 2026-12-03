package com.luiz.matheus.All_Game_Cook.Domain;

import jakarta.persistence.*;

@Entity
@Table(name = "Jogos")
public class Jogo {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;

    @Column(nullable = false)
    String nome;

    @OneToMany
    @JoinColumn(name = "receita_id", nullable = false)
    private Receita receita;

    public Jogo() {
    }

    public Jogo(String nome, Receita receita) {
        this.nome = nome;
        this.receita = receita;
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

    public Receita getReceita() {
        return receita;
    }

    public void setReceita(Receita receita) {
        this.receita = receita;
    }
}
