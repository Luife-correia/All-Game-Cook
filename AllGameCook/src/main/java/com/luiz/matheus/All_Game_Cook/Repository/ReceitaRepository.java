package com.luiz.matheus.All_Game_Cook.Repository;

import com.luiz.matheus.All_Game_Cook.Domain.Receita;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReceitaRepository extends JpaRepository< Receita, Long > {
}
