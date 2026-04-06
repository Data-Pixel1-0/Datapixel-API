package com.sena.datapixel.repository;

import com.sena.datapixel.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Busca al usuario por su nombre exacto
    Optional<Usuario> findByUsuario(String usuario);
}