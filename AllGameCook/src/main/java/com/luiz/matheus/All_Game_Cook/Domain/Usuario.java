package com.luiz.matheus.All_Game_Cook.Domain;

import com.luiz.matheus.All_Game_Cook.Enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;

import java.time.LocalDate;

@Entity
@Table(name = "Usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;

    @Column(nullable = false)
    String nome;

    @Column(nullable = false)
    @Email
    String email;

    @Column(nullable = false)
    String senha;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(nullable = false)
    LocalDate dataCriacao;

    // Executa esse método automaticamente antes de inserir o usuário no banco.
    @PrePersist
    public void prePersist() {
        LocalDate agora = LocalDate.now();
        this.dataCriacao = agora;
    }

    public Usuario() {
    }

    public Usuario(String nome, String email, String senha, Role role, LocalDate dataCriacao) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.role = role;
        this.dataCriacao = dataCriacao;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}
