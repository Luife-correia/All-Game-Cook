package com.luiz.matheus.All_Game_Cook.Repository;

import com.luiz.matheus.All_Game_Cook.Domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository< Usuario, Long > {
}
