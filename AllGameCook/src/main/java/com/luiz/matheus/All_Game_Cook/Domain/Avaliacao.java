package com.luiz.matheus.All_Game_Cook.Domain;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "Avaliacoes")
public class Avaliacao {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    long id;

    @Column(nullable = false)
    String comentario;

    @Column(nullable = false)
    LocalDate dataCriacao;

    @Column(nullable = false)
    int nota;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "receita_id", nullable = false)
    private Receita receita;

    // Executa esse método automaticamente antes de inserir o usuário no banco.
    @PrePersist
    public void prePersist() {
        LocalDate agora = LocalDate.now();
        this.dataCriacao = agora;
    }

    public Avaliacao() {
    }

    public Avaliacao(Receita receita, Usuario usuario, int nota, LocalDate dataCriacao, String comentario) {
        this.receita = receita;
        this.usuario = usuario;
        this.nota = nota;
        this.dataCriacao = dataCriacao;
        this.comentario = comentario;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Receita getReceita() {
        return receita;
    }

    public void setReceita(Receita receita) {
        this.receita = receita;
    }

    public long getId() {
        return id;
    }

}


