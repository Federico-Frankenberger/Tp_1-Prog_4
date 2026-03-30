package com.utn.tp1_backend.service;

import com.utn.tp1_backend.model.Usuario;
import com.utn.tp1_backend.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository repository;

    public List<Usuario> listarTodos() {
        return repository.findAll();
    }

    public List<Usuario> buscarPorUsuario(String term) {
        return repository.findByUsuarioContainingIgnoreCase(term);
    }

    public String cambiarEstadoBloqueo(Long id, String estado) {
        try {
            Usuario user = repository.findById(id)
                    .orElseThrow(() -> new Exception("Usuario no encontrado"));

            user.setBloqueado(estado); // Recibe 'Y' o 'N' [cite: 93]
            repository.save(user);
            return "OK";
        } catch (Exception e) {
            return e.getMessage();
        }
    }
}