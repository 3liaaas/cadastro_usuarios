package com.eliasrodriues.cadastro_usuarios.infrasctuture.repository;

import com.eliasrodriues.cadastro_usuarios.infrasctuture.entitys.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{

    Optional<Usuario> findByEmail(String email);

    void deleteByEmail(String email);
}
