package com.luiz.matheus.All_Game_Cook.Domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Jogos")
public class Jogo {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;

    @Column(nullable = false)
    String nome;

    @OneToMany(mappedBy = "jogo")
    private List<Receita> receitas;

    public Jogo() {
    }

    public Jogo(List<Receita> receitas, String nome) {
        this.receitas = receitas;
        this.nome = nome;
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

    public List<Receita> getReceitas() {
        return receitas;
    }

    public void setReceitas(List<Receita> receitas) {
        this.receitas = receitas;
    }
}
