package com.utn.tp1_backend.repository;

import com.utn.tp1_backend.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsuarioAndClave(String usuario, String clave);
    // Búsqueda por coincidencia parcial en el nombre de usuario
    List<Usuario> findByUsuarioContainingIgnoreCase(String usuario);
}
