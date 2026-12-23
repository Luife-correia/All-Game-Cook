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

    @Column(nullable = false)
    String imagemUrl;

    @OneToMany(mappedBy = "jogo")
    private List<Receita> receitas;

    public Jogo() {
    }

    public Jogo(String nome, String imagemUrl) {
        this.nome = nome;
        this.imagemUrl = imagemUrl;
    }

    public Long getId() {
        return id;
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

    public String getImagemUrl() {
        return imagemUrl;
    }

    public void setImagemUrl(String imagemUrl) {
        this.imagemUrl = imagemUrl;
    }

}
